package com.example.soccerapp.iterator;

import com.example.soccerapp.model.Team;
import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private List<Team> teams;
    private int currentIndex = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return teams != null && currentIndex < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            return null;
        }
        return teams.get(currentIndex++);
    }
}
