package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SimulatorActivity extends AppCompatActivity {

    RecyclerView rvSim;
    CrewAdapter adapter;
    TextView tvCount, tvNoCrew;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulator);

        rvSim = findViewById(R.id.rvSimulator);
        tvCount = findViewById(R.id.tvSimCount);
        tvNoCrew = findViewById(R.id.tvNoCrewSim);
        Button btnTrainSelected = findViewById(R.id.btnTrainSelected);
        Button btnToQuarters = findViewById(R.id.btnSimToQuarters);
        Button btnToMC = findViewById(R.id.btnSimToMissionControl);

        rvSim.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CrewAdapter(new ArrayList<>(), true, null);
        rvSim.setAdapter(adapter);

        btnTrainSelected.setOnClickListener(v -> trainSelected());
        btnToQuarters.setOnClickListener(v -> moveToQuarters());
        btnToMC.setOnClickListener(v -> moveToMissionControl());

        refreshList();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    void refreshList() {
        ArrayList<CrewMember> crew = ColonyManager.getInstance().simulator.listCrewMembers();
        adapter.updateData(crew);
        tvCount.setText(crew.size() + " crew in simulator");
        tvNoCrew.setVisibility(crew.isEmpty() ? View.VISIBLE : View.GONE);
    }

    void trainSelected() {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.isEmpty()) {
            Toast.makeText(this, "No crew selected!", Toast.LENGTH_SHORT).show();
            return;
        }
        int count = sel.size();
        Log.d("Simulator", "training " + count + " crew members");
        ColonyManager.getInstance().simulator.trainSelected(sel);
        Toast.makeText(this, "Trained " + count + " crew members.", Toast.LENGTH_SHORT).show();
        refreshList();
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
        refreshList();
    }

    void moveToMissionControl() {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.isEmpty()) {
            Toast.makeText(this, "No crew selected!", Toast.LENGTH_SHORT).show();
            return;
        }
        ColonyManager m = ColonyManager.getInstance();
        for (CrewMember cm : sel) {
            m.moveToMissionControl(cm);
        }
        Toast.makeText(this, "Moved to Mission Control.", Toast.LENGTH_SHORT).show();
        refreshList();
    }
}
