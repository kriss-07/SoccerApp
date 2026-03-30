package com.example.soccerapp.iterator;

import com.example.soccerapp.model.Player;
import java.util.List;

public class PlayerIterator implements CustomIterator<Player> {
    private List<Player> players;
    private int currentIndex = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }

    @Override
    public boolean hasNext() {
        return players != null && currentIndex < players.size();
    }

    @Override
    public Player next() {
        if (!hasNext()) {
            return null;
        }
        return players.get(currentIndex++);
    }
}
