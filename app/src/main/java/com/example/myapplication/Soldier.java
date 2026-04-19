package com.example.myapplication;

public class Soldier extends CrewMember {

    public Soldier(String name) {
        super(name, "Soldier", 9, 0, 16);
    }

    @Override
    public int getSpecializationBonus(String missionType) {
        if (missionType.equals("Combat")) return 2;
        return 0;
    }

    @Override
    public String useSpecial(CrewMember ally, Threat threat) {
        berserk = true;
        return name + " goes berserk! Next attack deals +4 damage but will take +2 extra damage.";
    }
}
