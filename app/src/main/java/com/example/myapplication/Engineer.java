package com.example.myapplication;

public class Engineer extends CrewMember {

    public Engineer(String name) {
        super(name, "Engineer", 6, 3, 19);
    }

    @Override
    public int getSpecializationBonus(String missionType) {
        if (missionType.equals("Repair")) return 2;
        return 0;
    }

    @Override
    public String useSpecial(CrewMember ally, Threat threat) {
        int heal = 3;
        energy += heal;
        if (energy > maxEnergy) energy = maxEnergy;
        return name + " uses field repair! Restored " + heal + " energy. (" + energy + "/" + maxEnergy + ")";
    }
}
