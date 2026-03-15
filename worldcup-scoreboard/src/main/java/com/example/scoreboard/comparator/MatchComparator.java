package com.example.scoreboard.comparator;

import com.example.scoreboard.domain.Match;
import java.util.Comparator;

public class MatchComparator implements Comparator<Match> {

    @Override
    public int compare(Match a, Match b) {

        int scoreCompare = Integer.compare(b.totalScore(), a.totalScore());
        if (scoreCompare != 0) return scoreCompare;

        int timeCompare = b.startTime().compareTo(a.startTime());
        if (timeCompare != 0) return timeCompare;

        return a.id().hashCode() - b.id().hashCode();
    }
}