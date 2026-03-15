package com.example.scoreboard.domain;

import java.time.Instant;

public final class Match {

    private final MatchId id;
    private final int homeScore;
    private final int awayScore;
    private final Instant startTime;

    public Match(MatchId id, int homeScore, int awayScore, Instant startTime) {
        this.id = id;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.startTime = startTime;
    }

    public Match withScore(int home, int away) {
        return new Match(id, home, away, startTime);
    }

    public int totalScore() {
        return homeScore + awayScore;
    }

    public MatchId id() { return id; }

    public int homeScore() { return homeScore; }

    public int awayScore() { return awayScore; }

    public Instant startTime() { return startTime; }
}