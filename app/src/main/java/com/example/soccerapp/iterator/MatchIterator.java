package com.example.soccerapp.iterator;

import com.example.soccerapp.model.Match;
import java.util.List;

public class MatchIterator implements CustomIterator<Match> {
    private List<Match> matches;
    private int currentIndex = 0;

    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }

    @Override
    public boolean hasNext() {
        return matches != null && currentIndex < matches.size();
    }

    @Override
    public Match next() {
        if (!hasNext()) {
            return null;
        }
        return matches.get(currentIndex++);
    }
}
