package com.example.myapplication;

public class Pilot extends CrewMember {

    public Pilot(String name) {
        super(name, "Pilot", 5, 4, 20);
    }

    @Override
    public int getSpecializationBonus(String missionType) {
        if (missionType.equals("Navigation")) return 2;
        return 0;
    }

    @Override
    public String useSpecial(CrewMember ally, Threat threat) {
        evading = true;
        return name + " begins evasive maneuvers! Will dodge the next attack.";
    }
}
