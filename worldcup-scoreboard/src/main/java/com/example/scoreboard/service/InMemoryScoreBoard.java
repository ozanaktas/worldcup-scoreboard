package com.example.scoreboard.service;

import com.example.scoreboard.comparator.MatchComparator;
import com.example.scoreboard.domain.Match;
import com.example.scoreboard.domain.MatchId;
import com.example.scoreboard.exception.MatchAlreadyExistsException;
import com.example.scoreboard.exception.MatchNotFoundException;
import com.example.scoreboard.validation.MatchValidator;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

public class InMemoryScoreBoard implements ScoreBoard {

    private final ConcurrentHashMap<MatchId, Match> matches =
            new ConcurrentHashMap<>();

    private final ConcurrentSkipListSet<Match> orderedMatches =
            new ConcurrentSkipListSet<>(new MatchComparator());

    @Override
    public void startMatch(String home, String away) {

        MatchValidator.validateTeams(home, away);

        MatchId id = new MatchId(home, away);
        Match match = new Match(id, 0, 0, Instant.now());

        Match existing = matches.putIfAbsent(id, match);

        if (existing != null)
            throw new MatchAlreadyExistsException();

        orderedMatches.add(match);
    }

    @Override
    public void updateScore(String home, String away, int homeScore, int awayScore) {

        MatchValidator.validateScore(homeScore, awayScore);

        MatchId id = new MatchId(home, away);
        Match oldMatch = matches.get(id);

        if (oldMatch == null)
            throw new MatchNotFoundException();

        Match updated = oldMatch.withScore(homeScore, awayScore);

        synchronized (this) {
            orderedMatches.remove(oldMatch);
            orderedMatches.add(updated);
            matches.put(id, updated);
        }
    }

    @Override
    public void finishMatch(String home, String away) {

        MatchId id = new MatchId(home, away);
        Match match = matches.remove(id);

        if (match == null)
            throw new MatchNotFoundException();

        orderedMatches.remove(match);
    }

    @Override
    public List<Match> getSummary() {
        return List.copyOf(orderedMatches);
    }
}