package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ColonyStatsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_colony_stats, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        loadStats(view);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getView() != null) loadStats(getView());
    }

    void loadStats(View view) {
        ColonyManager m = ColonyManager.getInstance();

        TextView tvRecruited = view.findViewById(R.id.tvTotalRecruited);
        TextView tvTotal = view.findViewById(R.id.tvTotalMissions);
        TextView tvSuccess = view.findViewById(R.id.tvSuccessfulMissions);
        TextView tvFailed = view.findViewById(R.id.tvFailedMissions);
        TextView tvCurrent = view.findViewById(R.id.tvCurrentCrew);
        TextView tvLocation = view.findViewById(R.id.tvLocationBreakdown);

        tvRecruited.setText("Total crew recruited: " + m.totalRecruited);
        tvTotal.setText("Total missions launched: " + m.totalMissions);
        tvSuccess.setText("Successful missions: " + m.successfulMissions);
        tvFailed.setText("Failed missions: " + (m.totalMissions - m.successfulMissions));
        int total = m.quarters.getCount() + m.simulator.getCount() + m.missionControl.getCount() + m.medbay.getCount();
        tvCurrent.setText("Current crew count: " + total);

        tvLocation.setText(
                "Quarters: " + m.quarters.getCount() + "\n" +
                "Simulator: " + m.simulator.getCount() + "\n" +
                "Mission Control: " + m.missionControl.getCount() + "\n" +
                "Medbay: " + m.medbay.getCount()
        );

        ProgressBar pbSuccessRate = view.findViewById(R.id.pbSuccessRate);
        TextView tvSuccessRateLabel = view.findViewById(R.id.tvSuccessRateLabel);
        if (m.totalMissions > 0) {
            int rate = (m.successfulMissions * 100) / m.totalMissions;
            pbSuccessRate.setProgress(rate);
            tvSuccessRateLabel.setText(m.successfulMissions + " of " + m.totalMissions + " successful (" + rate + "%)");
        } else {
            pbSuccessRate.setProgress(0);
            tvSuccessRateLabel.setText("No missions yet");
        }
    }
}
