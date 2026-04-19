package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MissionControlActivity extends AppCompatActivity {

    RecyclerView rvMC;
    CrewAdapter adapter;
    TextView tvCount, tvNoCrew;
    Spinner spinnerMissionType;

    String[] missionTypes = {"Combat", "Navigation", "Repair", "Research", "Medical"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission_control);

        rvMC = findViewById(R.id.rvMissionControl);
        tvCount = findViewById(R.id.tvMCCount);
        tvNoCrew = findViewById(R.id.tvNoCrewMC);
        spinnerMissionType = findViewById(R.id.spinnerMissionType);
        Button btnLaunch = findViewById(R.id.btnLaunchMission);
        Button btnToQuarters = findViewById(R.id.btnMCToQuarters);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, missionTypes);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMissionType.setAdapter(spinnerAdapter);

        rvMC.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CrewAdapter(new ArrayList<>(), true, null);
        rvMC.setAdapter(adapter);

        btnLaunch.setOnClickListener(v -> launchMission());
        btnToQuarters.setOnClickListener(v -> moveToQuarters());

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    void loadData() {
        ArrayList<CrewMember> crew = ColonyManager.getInstance().missionControl.listCrewMembers();
        adapter.updateData(crew);
        tvCount.setText(crew.size() + " crew");
        tvNoCrew.setVisibility(crew.isEmpty() ? View.VISIBLE : View.GONE);
    }

    void launchMission() {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.size() < 2 || sel.size() > 3) {
            Toast.makeText(this, getString(R.string.select_two), Toast.LENGTH_SHORT).show();
            return;
        }

        String missionType = missionTypes[spinnerMissionType.getSelectedItemPosition()];
        Log.d("MissionControl", "launching " + missionType + " with " + sel.get(0).getName() + " and " + sel.get(1).getName());

        Intent intent = new Intent(this, MissionActivity.class);
        intent.putExtra("crewAId", sel.get(0).getId());
        intent.putExtra("crewBId", sel.get(1).getId());
        intent.putExtra("crewCId", sel.size() == 3 ? sel.get(2).getId() : -1);
        intent.putExtra("missionType", missionType);
        startActivity(intent);
    }

    void moveToQuarters() {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.isEmpty()) {
            Toast.makeText(this, "No crew selected!", Toast.LENGTH_SHORT).show();
            return;
        }
        ColonyManager m = ColonyManager.getInstance();
        for (CrewMember cm : sel) {
            m.moveToQuarters(cm);
        }
        Toast.makeText(this, "Moved to quarters.", Toast.LENGTH_SHORT).show();
        loadData();
    }
}
