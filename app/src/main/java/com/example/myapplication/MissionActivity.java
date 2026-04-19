package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MissionActivity extends AppCompatActivity {

    TextView tvMissionTitle, tvTurnIndicator, tvMissionLog;
    TextView tvCrewAName, tvCrewAHp, tvCrewBName, tvCrewBHp, tvCrewCName, tvCrewCHp, tvThreatName, tvThreatHp;
    ProgressBar pbCrewA, pbCrewB, pbCrewC, pbThreat;
    ImageView ivCrewA, ivCrewB, ivCrewC;
    LinearLayout panelCrewA, panelCrewB, panelCrewC, layoutActionButtons;
    Button btnAttack, btnDefend, btnSpecial, btnFinish;
    ScrollView scrollLog;

    ArrayList<CrewMember> squad = new ArrayList<>();
    Threat threat;
    String missionType;
    int currentIndex = 0;
    boolean missionOver = false;
    int roundNumber = 1;
    String battleLog = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission);

        tvMissionTitle = findViewById(R.id.tvMissionTitle);
        tvTurnIndicator = findViewById(R.id.tvTurnIndicator);
        tvMissionLog = findViewById(R.id.tvMissionLog);
        tvCrewAName = findViewById(R.id.tvCrewAName);
        tvCrewAHp = findViewById(R.id.tvCrewAHp);
        tvCrewBName = findViewById(R.id.tvCrewBName);
        tvCrewBHp = findViewById(R.id.tvCrewBHp);
        tvCrewCName = findViewById(R.id.tvCrewCName);
        tvCrewCHp = findViewById(R.id.tvCrewCHp);
        tvThreatName = findViewById(R.id.tvThreatName);
        tvThreatHp = findViewById(R.id.tvThreatHp);
        pbCrewA = findViewById(R.id.pbCrewA);
        pbCrewB = findViewById(R.id.pbCrewB);
        pbCrewC = findViewById(R.id.pbCrewC);
        pbThreat = findViewById(R.id.pbThreat);
        ivCrewA = findViewById(R.id.ivCrewA);
        ivCrewB = findViewById(R.id.ivCrewB);
        ivCrewC = findViewById(R.id.ivCrewC);
        panelCrewA = findViewById(R.id.panelCrewA);
        panelCrewB = findViewById(R.id.panelCrewB);
        panelCrewC = findViewById(R.id.panelCrewC);
        layoutActionButtons = findViewById(R.id.layoutActionButtons);
        btnAttack = findViewById(R.id.btnAttack);
        btnDefend = findViewById(R.id.btnDefend);
        btnSpecial = findViewById(R.id.btnSpecial);
        btnFinish = findViewById(R.id.btnFinishMission);
        scrollLog = findViewById(R.id.scrollLog);

        int idA = getIntent().getIntExtra("crewAId", -1);
        int idB = getIntent().getIntExtra("crewBId", -1);
        int idC = getIntent().getIntExtra("crewCId", -1);
        missionType = getIntent().getStringExtra("missionType");

        ColonyManager m = ColonyManager.getInstance();
        CrewMember crewA = m.missionControl.getCrewMember(idA);
        CrewMember crewB = m.missionControl.getCrewMember(idB);

        if (crewA == null || crewB == null) {
            finish();
            return;
        }

        squad.add(crewA);
        squad.add(crewB);
        crewA.resetBattleState();
        crewB.resetBattleState();

        CrewMember crewC = idC != -1 ? m.missionControl.getCrewMember(idC) : null;
        if (crewC != null) {
            squad.add(crewC);
            crewC.resetBattleState();
            panelCrewC.setVisibility(View.VISIBLE);
            ivCrewC.setImageResource(getIconRes(crewC.getSpecialization()));
            tvCrewCName.setText(crewC.getName() + "\n(" + crewC.getSpecialization() + ")");
        }

        threat = m.generateThreat(missionType);
        m.totalMissions++;

        tvMissionTitle.setText("Mission: " + missionType + " - " + threat.getName());
        tvThreatName.setText(threat.getName());
        ivCrewA.setImageResource(getIconRes(crewA.getSpecialization()));
        tvCrewAName.setText(crewA.getName() + "\n(" + crewA.getSpecialization() + ")");
        ivCrewB.setImageResource(getIconRes(crewB.getSpecialization()));
        tvCrewBName.setText(crewB.getName() + "\n(" + crewB.getSpecialization() + ")");
        updateHealthBars();

        appendLog("Mission: " + missionType);
        appendLog("Enemy: " + threat.getName());
        if (crewC != null) {
            appendLog("Crew: " + crewA.getName() + ", " + crewB.getName() + " & " + crewC.getName());
        } else {
            appendLog("Crew: " + crewA.getName() + " & " + crewB.getName());
        }
        appendLog("--- Round 1 ---");
        setupTurn();

        btnAttack.setOnClickListener(v -> performAction("ATTACK"));
        btnDefend.setOnClickListener(v -> performAction("DEFEND"));
        btnSpecial.setOnClickListener(v -> performAction("SPECIAL"));
        btnFinish.setOnClickListener(v -> finish());
    }

    void updateHealthBars() {
        if (!squad.isEmpty()) {
            CrewMember a = squad.get(0);
            pbCrewA.setMax(a.getMaxEnergy());
            pbCrewA.setProgress(a.getEnergy());
            tvCrewAHp.setText(a.getEnergy() + "/" + a.getMaxEnergy());
        }
        if (squad.size() > 1) {
            CrewMember b = squad.get(1);
            pbCrewB.setMax(b.getMaxEnergy());
            pbCrewB.setProgress(b.getEnergy());
            tvCrewBHp.setText(b.getEnergy() + "/" + b.getMaxEnergy());
        }
        if (squad.size() > 2) {
            CrewMember c = squad.get(2);
            pbCrewC.setMax(c.getMaxEnergy());
            pbCrewC.setProgress(c.getEnergy());
            tvCrewCHp.setText(c.getEnergy() + "/" + c.getMaxEnergy());
        }
        pbThreat.setMax(threat.getMaxEnergy());
        pbThreat.setProgress(threat.getEnergy());
        tvThreatHp.setText(threat.getEnergy() + "/" + threat.getMaxEnergy());
    }

    void setupTurn() {
        if (missionOver || squad.isEmpty()) return;
        currentIndex = currentIndex % squad.size();
        CrewMember current = squad.get(currentIndex);
        tvTurnIndicator.setText("Turn: " + current.getName() + " (" + current.getSpecialization() + ")");
        panelCrewA.setAlpha(currentIndex == 0 ? 1.0f : 0.5f);
        panelCrewB.setAlpha(currentIndex == 1 ? 1.0f : 0.5f);
        panelCrewC.setAlpha(currentIndex == 2 ? 1.0f : 0.5f);
        btnAttack.setEnabled(true);
        btnDefend.setEnabled(true);
        btnSpecial.setEnabled(true);
    }

    void performAction(String action) {
        if (missionOver || squad.isEmpty()) return;
        btnAttack.setEnabled(false);
        btnDefend.setEnabled(false);
        btnSpecial.setEnabled(false);

        CrewMember current = squad.get(currentIndex);
        CrewMember ally = squad.size() > 1 ? squad.get((currentIndex + 1) % squad.size()) : null;
        int random = (int) (Math.random() * 3);
        boolean applyBerserkPenalty = false;

        if (action.equals("ATTACK")) {
            int specBonus = current.getSpecializationBonus(missionType);
            int analyzeBonus = current.analyzeBonus;
            boolean wasBerserk = current.berserk;
            int berserkBonus = wasBerserk ? 4 : 0;
            applyBerserkPenalty = wasBerserk;

            current.analyzeBonus = 0;
            current.berserk = false;

            int attackPower = current.act() + specBonus + analyzeBonus + berserkBonus + random;
            int dmgDealt = Math.max(0, attackPower - threat.getResilience());
            threat.defend(attackPower);

            appendLog(current.getName() + " attacks!");
            if (specBonus > 0) appendLog("  spec bonus: +" + specBonus);
            if (analyzeBonus > 0) appendLog("  analyze bonus: +" + analyzeBonus);
            if (wasBerserk) appendLog("  berserk bonus: +" + berserkBonus);
            appendLog("  dealt " + dmgDealt + " damage");
            appendLog("  " + threat.getName() + ": " + threat.getEnergy() + "/" + threat.getMaxEnergy());

            if (threat.isDefeated()) {
                updateHealthBars();
                missionSuccess();
                return;
            }

        } else if (action.equals("DEFEND")) {
            current.defending = true;
            appendLog(current.getName() + " defends! (+3 resilience)");

        } else {
            String specialLog = current.useSpecial(ally, threat);
            appendLog(specialLog);
            updateHealthBars();

            if (threat.isDefeated()) {
                missionSuccess();
                return;
            }
        }

        int threatRandom = (int) (Math.random() * 3);
        int threatAttack = threat.attack() + threatRandom;

        if (current.evading) {
            appendLog(current.getName() + " evades the attack!");
            current.evading = false;
        } else {
            int beforeEnergy = current.getEnergy();
            current.defend(threatAttack);
            int dmgTaken = beforeEnergy - current.getEnergy();
            if (applyBerserkPenalty) {
                current.setEnergy(current.getEnergy() - 2);
                dmgTaken += 2;
            }
            appendLog(threat.getName() + " attacks " + current.getName());
            appendLog("  dealt " + dmgTaken + " damage");
            appendLog("  " + current.getName() + ": " + current.getEnergy() + "/" + current.getMaxEnergy());
        }

        updateHealthBars();

        if (current.isDefeated()) {
            appendLog(current.getName() + " is knocked out! Sent to medbay.");
            ColonyManager.getInstance().sendToMedbay(current);
            current.missionsCompleted++;
            squad.remove(currentIndex);

            if (squad.isEmpty()) {
                missionFailed();
                return;
            }
            if (currentIndex >= squad.size()) {
                currentIndex = 0;
                roundNumber++;
                appendLog("--- Round " + roundNumber + " ---");
            }
        } else {
            currentIndex++;
            if (currentIndex >= squad.size()) {
                currentIndex = 0;
                roundNumber++;
                appendLog("--- Round " + roundNumber + " ---");
            }
        }
        setupTurn();
    }

    void missionSuccess() {
        missionOver = true;
        appendLog("** Mission success! **");
        for (CrewMember cm : squad) {
            cm.gainExperience(1);
            cm.missionsCompleted++;
            cm.wins++;
            appendLog(cm.getName() + " gets 1 XP! (total: " + cm.getExperience() + ")");
        }
        ColonyManager.getInstance().successfulMissions++;
        tvTurnIndicator.setText("Victory!");
        layoutActionButtons.setVisibility(View.GONE);
        btnFinish.setVisibility(View.VISIBLE);
        updateHealthBars();
    }

    void missionFailed() {
        missionOver = true;
        appendLog("** Mission failed **");
        appendLog("All crew knocked out.");
        tvTurnIndicator.setText("Mission failed.");
        layoutActionButtons.setVisibility(View.GONE);
        btnFinish.setVisibility(View.VISIBLE);
    }

    void appendLog(String text) {
        battleLog += text + "\n";
        tvMissionLog.setText(battleLog);
        scrollLog.post(() -> scrollLog.fullScroll(ScrollView.FOCUS_DOWN));
    }

    int getIconRes(String spec) {
        switch (spec) {
            case "Engineer": return R.drawable.ic_engineer;
            case "Medic": return R.drawable.ic_medic;
            case "Scientist": return R.drawable.ic_scientist;
            case "Soldier": return R.drawable.ic_soldier;
            default: return R.drawable.ic_pilot;
        }
    }
}
