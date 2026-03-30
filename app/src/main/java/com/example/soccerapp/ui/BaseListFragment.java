package com.example.soccerapp.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.SoccerEntity;
import com.example.soccerapp.repository.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class BaseListFragment<T extends SoccerEntity> extends Fragment {

    protected Repository<T> repository;
    protected GenericAdapter<T> adapter;

    protected abstract Repository<T> createRepository();
    protected abstract void loadInitialData(DataProvider<T> provider, Repository<T> repo);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // We do a hack to avoid needing R.layout compilation dependency if R fails to generate:
        // Actually R file will generate fine since we've structured it properly.
        int layoutId = getResources().getIdentifier("fragment_list", "layout", requireActivity().getPackageName());
        if (layoutId == 0) return new View(requireContext()); // fail-safe bounds
        View view = inflater.inflate(layoutId, container, false);

        repository = createRepository();
        DataProvider<T> dataProvider = new DataProvider<>();
        loadInitialData(dataProvider, repository);

        int rvId = getResources().getIdentifier("recyclerView", "id", requireActivity().getPackageName());
        RecyclerView recyclerView = view.findViewById(rvId);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Lambda Usage 4: Click Handlers
        adapter = new GenericAdapter<>(repository.getAll(), item -> {
            Toast.makeText(requireContext(), "Clicked: " + item.getName(), Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        setupSearchAndSort(view);
        return view;
    }

    private void setupSearchAndSort(View view) {
        String pkg = requireActivity().getPackageName();
        EditText searchInput = view.findViewById(getResources().getIdentifier("editSearch", "id", pkg));
        Button btnSortAsc = view.findViewById(getResources().getIdentifier("btnSortAsc", "id", pkg));
        Button btnSortDesc = view.findViewById(getResources().getIdentifier("btnSortDesc", "id", pkg));

        // TextWatcher with manual inline or Lambda logic for searching
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().toLowerCase();
                // Lambda Usage 1: Filtering collections with Predicate Lambda functions
                List<T> filteredData = repository.filter(item ->
                    item.getName().toLowerCase().contains(query)
                );
                adapter.updateList(filteredData);
            }
        });

        // Lambda Usage 2: Comparator lambda for sorting ASC
        btnSortAsc.setOnClickListener(v -> {
            List<T> currentList = new ArrayList<>(repository.getAll()); // Or fetch from the adapter if filtered
            currentList.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
            adapter.updateList(currentList);
        });

        // Lambda Usage 3: Comparator lambda for sorting DESC
        btnSortDesc.setOnClickListener(v -> {
            List<T> currentList = new ArrayList<>(repository.getAll());
            currentList.sort((a, b) -> b.getName().compareToIgnoreCase(a.getName()));
            adapter.updateList(currentList);
        });
    }
}
