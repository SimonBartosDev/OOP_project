package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CrewStatsFragment extends Fragment {

    RecyclerView rvStats;
    StatsAdapter statsAdapter;
    TextView tvNoCrew;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_crew_stats, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        rvStats = view.findViewById(R.id.rvCrewStats);
        tvNoCrew = view.findViewById(R.id.tvNoCrewStats);
        rvStats.setLayoutManager(new LinearLayoutManager(getContext()));
        statsAdapter = new StatsAdapter(new ArrayList<>());
        rvStats.setAdapter(statsAdapter);
        loadStats();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadStats();
    }

    void loadStats() {
        if (statsAdapter == null) return;
        ArrayList<CrewMember> all = ColonyManager.getInstance().getAllCrew();
        statsAdapter.updateData(all);
        if (tvNoCrew != null) {
            tvNoCrew.setVisibility(all.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }
}
