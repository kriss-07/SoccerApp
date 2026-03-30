package com.example.soccerapp.ui;

import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Match;
import com.example.soccerapp.repository.Repository;
import com.example.soccerapp.repository.MatchRepository;

public class MatchesFragment extends BaseListFragment<Match> {
    @Override
    protected Repository<Match> createRepository() {
        return new MatchRepository();
    }

    @Override
    protected void loadInitialData(DataProvider<Match> provider, Repository<Match> repo) {
        repo.addAll(provider.getSampleData(Match.class));
    }
}
