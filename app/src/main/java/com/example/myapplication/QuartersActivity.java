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

public class QuartersActivity extends AppCompatActivity {

    RecyclerView rvQuarters;
    CrewAdapter adapter;
    TextView tvCount, tvNoCrew;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quarters);

        rvQuarters = findViewById(R.id.rvQuarters);
        tvCount = findViewById(R.id.tvQuartersCount);
        tvNoCrew = findViewById(R.id.tvNoCrewQuarters);
        Button btnToSim = findViewById(R.id.btnToSimulator);
        Button btnToMC = findViewById(R.id.btnToMissionControl);

        rvQuarters.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CrewAdapter(new ArrayList<>(), true, null);
        rvQuarters.setAdapter(adapter);

        btnToSim.setOnClickListener(v -> moveSelected("Simulator"));
        btnToMC.setOnClickListener(v -> moveSelected("MissionControl"));

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    void loadData() {
        ArrayList<CrewMember> crew = ColonyManager.getInstance().quarters.listCrewMembers();
        Log.d("Quarters", "crew in quarters: " + crew.size());
        adapter.updateData(crew);
        tvCount.setText(crew.size() + " crew");
        tvNoCrew.setVisibility(crew.isEmpty() ? View.VISIBLE : View.GONE);
    }

    void moveSelected(String destination) {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.isEmpty()) {
            Toast.makeText(this, "No crew selected!", Toast.LENGTH_SHORT).show();
            return;
        }
        ColonyManager m = ColonyManager.getInstance();
        for (CrewMember cm : sel) {
            if (destination.equals("Simulator")) {
                m.moveToSimulator(cm);
            } else {
                m.moveToMissionControl(cm);
            }
        }
        Toast.makeText(this, "Moved " + sel.size() + " to " + destination, Toast.LENGTH_SHORT).show();
        loadData();
    }
}
