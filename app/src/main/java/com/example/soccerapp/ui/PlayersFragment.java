package com.example.soccerapp.ui;

import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.repository.Repository;
import com.example.soccerapp.repository.PlayerRepository;

public class PlayersFragment extends BaseListFragment<Player> {
    @Override
    protected Repository<Player> createRepository() {
        return new PlayerRepository();
    }

    @Override
    protected void loadInitialData(DataProvider<Player> provider, Repository<Player> repo) {
        repo.addAll(provider.getSampleData(Player.class));
    }
}
