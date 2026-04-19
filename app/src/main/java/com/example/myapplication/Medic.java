package com.example.myapplication;

public class Medic extends CrewMember {

    public Medic(String name) {
        super(name, "Medic", 7, 2, 18);
    }

    @Override
    public int getSpecializationBonus(String missionType) {
        if (missionType.equals("Medical")) return 2;
        return 0;
    }

    @Override
    public String useSpecial(CrewMember ally, Threat threat) {
        int heal = 5;
        if (ally != null) {
            ally.energy += heal;
            if (ally.energy > ally.maxEnergy) ally.energy = ally.maxEnergy;
            return name + " heals " + ally.getName() + " for " + heal + " energy! (" + ally.energy + "/" + ally.maxEnergy + ")";
        }
        energy += heal;
        if (energy > maxEnergy) energy = maxEnergy;
        return name + " heals self for " + heal + " energy! (" + energy + "/" + maxEnergy + ")";
    }
}
