package com.example.myapplication;

public class Scientist extends CrewMember {

    public Scientist(String name) {
        super(name, "Scientist", 8, 1, 17);
    }

    @Override
    public int getSpecializationBonus(String missionType) {
        if (missionType.equals("Research")) return 2;
        return 0;
    }

    @Override
    public String useSpecial(CrewMember ally, Threat threat) {
        analyzeBonus = 5;
        return name + " analyzes the threat! Next attack deals +5 damage.";
    }
}
