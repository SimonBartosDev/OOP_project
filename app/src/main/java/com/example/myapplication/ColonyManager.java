package com.example.myapplication;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class ColonyManager implements Serializable {
    private static final long serialVersionUID = 1L;
    private static transient ColonyManager instance;

    public Quarters quarters;
    public Simulator simulator;
    public MissionControl missionControl;
    public Medbay medbay;

    public int totalMissions = 0;
    public int successfulMissions = 0;
    public int totalRecruited = 0;
    private int nextCrewId = 1;

    private ColonyManager() {
        quarters = new Quarters();
        simulator = new Simulator();
        missionControl = new MissionControl();
        medbay = new Medbay();
    }

    public static ColonyManager getInstance() {
        if (instance == null) {
            instance = new ColonyManager();
        }
        return instance;
    }

    public static void setInstance(ColonyManager cm) {
        instance = cm;
    }

    public CrewMember recruit(String name, String type) {
        CrewMember cm;
        switch (type) {
            case "Engineer": cm = new Engineer(name); break;
            case "Medic": cm = new Medic(name); break;
            case "Scientist": cm = new Scientist(name); break;
            case "Soldier": cm = new Soldier(name); break;
            default: cm = new Pilot(name); break;
        }
        cm.setId(nextCrewId++);
        totalRecruited++;
        quarters.createCrewMember(cm);
        return cm;
    }

    public void moveToSimulator(CrewMember cm) {
        quarters.removeCrewMember(cm.getId());
        missionControl.removeCrewMember(cm.getId());
        medbay.removeCrewMember(cm.getId());
        simulator.addCrewMember(cm);
    }

    public void moveToMissionControl(CrewMember cm) {
        quarters.removeCrewMember(cm.getId());
        simulator.removeCrewMember(cm.getId());
        medbay.removeCrewMember(cm.getId());
        missionControl.addCrewMember(cm);
    }

    public void moveToQuarters(CrewMember cm) {
        simulator.removeCrewMember(cm.getId());
        missionControl.removeCrewMember(cm.getId());
        medbay.removeCrewMember(cm.getId());
        cm.restoreEnergy();
        quarters.addCrewMember(cm);
    }

    public void sendToMedbay(CrewMember cm) {
        missionControl.removeCrewMember(cm.getId());
        simulator.removeCrewMember(cm.getId());
        cm.gainExperience(-1);
        cm.setEnergy(cm.getMaxEnergy() / 2);
        medbay.addCrewMember(cm);
    }

    public ArrayList<CrewMember> getAllCrew() {
        ArrayList<CrewMember> all = new ArrayList<>();
        all.addAll(quarters.listCrewMembers());
        all.addAll(simulator.listCrewMembers());
        all.addAll(missionControl.listCrewMembers());
        all.addAll(medbay.listCrewMembers());
        return all;
    }

    public Threat generateThreat(String missionType) {
        int diff = totalMissions;
        int skill = 4 + diff;
        int resilience = 2;
        int maxEnergy = 20 + diff * 2;

        String threatName = "Unknown Threat";

        if (missionType.equals("Combat")) {
            String[] names = {"Alien Raiders", "Rogue Drones", "Space Pirates"};
            threatName = names[diff % names.length];
        } else if (missionType.equals("Navigation")) {
            String[] names = {"Asteroid Storm", "Gravity Anomaly", "Debris Field"};
            threatName = names[diff % names.length];
        } else if (missionType.equals("Repair")) {
            String[] names = {"Hull Breach", "System Failure", "Reactor Overload"};
            threatName = names[diff % names.length];
        } else if (missionType.equals("Research")) {
            String[] names = {"Solar Flare", "Quantum Rift", "Anomalous Signal"};
            threatName = names[diff % names.length];
        } else if (missionType.equals("Medical")) {
            String[] names = {"Virus Outbreak", "Radiation Leak", "Bio-Contamination"};
            threatName = names[diff % names.length];
        }

        return new Threat(threatName, skill, resilience, maxEnergy);
    }

    public void saveToFile(Context context) {
        try {
            FileOutputStream fos = context.openFileOutput("colony.dat", Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ColonyManager loadFromFile(Context context) {
        try {
            FileInputStream fis = context.openFileInput("colony.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            ColonyManager loaded = (ColonyManager) ois.readObject();
            ois.close();
            fis.close();
            return loaded;
        } catch (Exception e) {
            return null;
        }
    }
}
