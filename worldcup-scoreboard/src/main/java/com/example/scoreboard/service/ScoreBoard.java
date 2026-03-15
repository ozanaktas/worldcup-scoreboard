package com.example.scoreboard.service;

import com.example.scoreboard.domain.Match;
import java.util.List;

public interface ScoreBoard {

    void startMatch(String home, String away);

    void updateScore(String home, String away, int homeScore, int awayScore);

    void finishMatch(String home, String away);

    List<Match> getSummary();
}