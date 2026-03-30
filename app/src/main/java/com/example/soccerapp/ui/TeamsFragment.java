package com.example.soccerapp.ui;

import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Team;
import com.example.soccerapp.repository.Repository;
import com.example.soccerapp.repository.TeamRepository;

public class TeamsFragment extends BaseListFragment<Team> {
    @Override
    protected Repository<Team> createRepository() {
        return new TeamRepository();
    }

    @Override
    protected void loadInitialData(DataProvider<Team> provider, Repository<Team> repo) {
        repo.addAll(provider.getSampleData(Team.class));
    }
}
