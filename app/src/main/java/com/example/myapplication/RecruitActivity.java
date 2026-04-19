package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RecruitActivity extends AppCompatActivity {

    EditText etName;
    RadioGroup rgSpec;
    TextView tvSpecInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recruit);

        etName = findViewById(R.id.etCrewName);
        rgSpec = findViewById(R.id.rgSpecialization);
        tvSpecInfo = findViewById(R.id.tvSpecInfo);
        Button btnCreate = findViewById(R.id.btnCreate);
        Button btnCancel = findViewById(R.id.btnCancel);

        rgSpec.setOnCheckedChangeListener((group, checkedId) -> updateSpecInfo(checkedId));
        updateSpecInfo(R.id.rbPilot);

        btnCreate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name.", Toast.LENGTH_SHORT).show();
                return;
            }

            String type = getSelectedType();
            ColonyManager.getInstance().recruit(name, type);
            Toast.makeText(this, name + " (" + type + ") recruited!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnCancel.setOnClickListener(v -> finish());
    }

    String getSelectedType() {
        int id = rgSpec.getCheckedRadioButtonId();
        if (id == R.id.rbEngineer) return "Engineer";
        if (id == R.id.rbMedic) return "Medic";
        if (id == R.id.rbScientist) return "Scientist";
        if (id == R.id.rbSoldier) return "Soldier";
        return "Pilot";
    }

    void updateSpecInfo(int checkedId) {
        String info;
        if (checkedId == R.id.rbPilot) {
            info = "Pilots excel at Navigation missions.\nSpecial: Evasive Maneuvers — dodge the next attack.";
        } else if (checkedId == R.id.rbEngineer) {
            info = "Engineers excel at Repair missions.\nSpecial: Field Repair — restore 3 energy.";
        } else if (checkedId == R.id.rbMedic) {
            info = "Medics excel at Medical missions.\nSpecial: Emergency Heal — restore 5 energy to ally (or self).";
        } else if (checkedId == R.id.rbScientist) {
            info = "Scientists excel at Research missions.\nSpecial: Analyze — next attack deals +5 damage.";
        } else if (checkedId == R.id.rbSoldier) {
            info = "Soldiers excel at Combat missions.\nSpecial: Berserk — next attack +4 damage, but take +2 extra damage.";
        } else {
            info = "";
        }
        tvSpecInfo.setText(info);
    }
}
