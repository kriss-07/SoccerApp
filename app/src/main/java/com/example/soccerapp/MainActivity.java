package com.example.soccerapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import com.example.soccerapp.ui.TeamsFragment;
import com.example.soccerapp.ui.PlayersFragment;
import com.example.soccerapp.ui.MatchesFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        int layoutId = getResources().getIdentifier("activity_main", "layout", getPackageName());
        setContentView(layoutId);

        int tabId = getResources().getIdentifier("tabLayout", "id", getPackageName());
        int pagerId = getResources().getIdentifier("viewPager", "id", getPackageName());

        TabLayout tabLayout = findViewById(tabId);
        ViewPager2 viewPager = findViewById(pagerId);

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0: tab.setText("Teams"); break;
                        case 1: tab.setText("Players"); break;
                        case 2: tab.setText("Matches"); break;
                    }
                }
        ).attach();
    }

    private static class ViewPagerAdapter extends FragmentStateAdapter {
        public ViewPagerAdapter(@NonNull AppCompatActivity activity) {
            super(activity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0: return new TeamsFragment();
                case 1: return new PlayersFragment();
                case 2: return new MatchesFragment();
                default: return new TeamsFragment();
            }
        }

        @Override
        public int getItemCount() {
            return 3;
        }
    }
}
