package com.example.scoreboard.validation;

import com.example.scoreboard.exception.InvalidMatchException;

public class MatchValidator {

    public static void validateTeams(String home, String away) {

        if (home == null || away == null)
            throw new InvalidMatchException("Teams cannot be null");

        if (home.isBlank() || away.isBlank())
            throw new InvalidMatchException("Teams cannot be empty");

        if (home.equalsIgnoreCase(away))
            throw new InvalidMatchException("Teams must be different");
    }

    public static void validateScore(int home, int away) {

        if (home < 0 || away < 0)
            throw new InvalidMatchException("Score cannot be negative");
    }
}