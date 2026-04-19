package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvQuartersCount, tvSimCount, tvMCCount, tvMedbayCount, tvMissionCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuartersCount = findViewById(R.id.tvQuartersCount);
        tvSimCount = findViewById(R.id.tvSimCount);
        tvMCCount = findViewById(R.id.tvMCCount);
        tvMedbayCount = findViewById(R.id.tvMedbayCount);
        tvMissionCount = findViewById(R.id.tvMissionCount);

        Button btnRecruitCrew = findViewById(R.id.btnRecruitCrew);
        Button btnQuarters = findViewById(R.id.btnQuarters);
        Button btnSimulator = findViewById(R.id.btnSimulator);
        Button btnMissionControl = findViewById(R.id.btnMissionControl);
        Button btnMedbay = findViewById(R.id.btnMedbay);
        Button btnStatistics = findViewById(R.id.btnStatistics);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnLoad = findViewById(R.id.btnLoad);

        btnRecruitCrew.setOnClickListener(v -> startActivity(new Intent(this, RecruitActivity.class)));
        btnQuarters.setOnClickListener(v -> startActivity(new Intent(this, QuartersActivity.class)));
        btnSimulator.setOnClickListener(v -> startActivity(new Intent(this, SimulatorActivity.class)));
        btnMissionControl.setOnClickListener(v -> startActivity(new Intent(this, MissionControlActivity.class)));
        btnMedbay.setOnClickListener(v -> startActivity(new Intent(this, MedbayActivity.class)));
        btnStatistics.setOnClickListener(v -> startActivity(new Intent(this, StatisticsActivity.class)));

        btnSave.setOnClickListener(v -> {
            ColonyManager.getInstance().saveToFile(this);
            Toast.makeText(this, getString(R.string.saved_ok), Toast.LENGTH_SHORT).show();
        });

        btnLoad.setOnClickListener(v -> {
            ColonyManager loaded = ColonyManager.loadFromFile(this);
            if (loaded != null) {
                ColonyManager.setInstance(loaded);
                refreshCounts();
                Toast.makeText(this, getString(R.string.loaded_ok), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, getString(R.string.load_failed), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshCounts();
    }

    void refreshCounts() {
        ColonyManager m = ColonyManager.getInstance();
        tvQuartersCount.setText(String.valueOf(m.quarters.getCount()));
        tvSimCount.setText(String.valueOf(m.simulator.getCount()));
        tvMCCount.setText(String.valueOf(m.missionControl.getCount()));
        tvMedbayCount.setText(String.valueOf(m.medbay.getCount()));
        tvMissionCount.setText("Missions: " + m.totalMissions + " total, " + m.successfulMissions + " successful");
    }
}
