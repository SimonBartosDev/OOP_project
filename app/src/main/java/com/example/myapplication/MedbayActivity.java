package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MedbayActivity extends AppCompatActivity {

    RecyclerView rvMedbay;
    CrewAdapter adapter;
    TextView tvCount, tvNoCrew;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medbay);

        rvMedbay = findViewById(R.id.rvMedbay);
        tvCount = findViewById(R.id.tvMedbayCount);
        tvNoCrew = findViewById(R.id.tvNoCrewMedbay);
        Button btnDischarge = findViewById(R.id.btnDischarge);

        rvMedbay.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CrewAdapter(new ArrayList<>(), true, null);
        rvMedbay.setAdapter(adapter);

        btnDischarge.setOnClickListener(v -> dischargeSelected());

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    void loadData() {
        ArrayList<CrewMember> crew = ColonyManager.getInstance().medbay.listCrewMembers();
        adapter.updateData(crew);
        tvCount.setText(crew.size() + " crew");
        tvNoCrew.setVisibility(crew.isEmpty() ? View.VISIBLE : View.GONE);
    }

    void dischargeSelected() {
        ArrayList<CrewMember> sel = adapter.getSelected();
        if (sel.isEmpty()) {
            Toast.makeText(this, "No crew selected!", Toast.LENGTH_SHORT).show();
            return;
        }
        ColonyManager m = ColonyManager.getInstance();
        for (CrewMember cm : sel) {
            m.medbay.discharge(cm, m.quarters);
        }
        Toast.makeText(this, sel.size() + " crew sent to quarters.", Toast.LENGTH_SHORT).show();
        loadData();
    }
}
