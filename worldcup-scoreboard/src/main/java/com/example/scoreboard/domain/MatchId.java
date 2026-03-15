package com.example.scoreboard.domain;

import java.util.Objects;

public final class MatchId {

    private final String home;
    private final String away;

    public MatchId(String home, String away) {
        this.home = home;
        this.away = away;
    }

    public String home() { return home; }

    public String away() { return away; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MatchId id)) return false;

        return home.equalsIgnoreCase(id.home) &&
               away.equalsIgnoreCase(id.away);
    }

    @Override
    public int hashCode() {
        return Objects.hash(home.toLowerCase(), away.toLowerCase());
    }
}