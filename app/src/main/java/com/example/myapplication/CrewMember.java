package com.example.myapplication;

import java.io.Serializable;

public abstract class CrewMember implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected String specialization;
    protected int skill;
    protected int resilience;
    protected int experience;
    protected int energy;
    protected int maxEnergy;
    protected int id;

    public int missionsCompleted = 0;
    public int wins = 0;
    public int trainingSessions = 0;

    public transient boolean evading = false;
    public transient boolean defending = false;
    public transient boolean berserk = false;
    public transient int analyzeBonus = 0;

    public CrewMember(String name, String specialization, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.specialization = specialization;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.experience = 0;
    }

    public int act() {
        return skill + experience;
    }

    public int getSpecializationBonus(String missionType) {
        return 0;
    }

    public String useSpecial(CrewMember ally, Threat threat) {
        return name + " has no special ability.";
    }

    public void resetBattleState() {
        evading = false;
        defending = false;
        berserk = false;
        analyzeBonus = 0;
    }

    public void defend(int attackPower) {
        int bonus = defending ? 3 : 0;
        defending = false;
        int dmg = Math.max(0, attackPower - resilience - bonus);
        energy = Math.max(0, energy - dmg);
    }

    public boolean isDefeated() {
        return energy <= 0;
    }

    public void gainExperience(int xp) {
        experience += xp;
        if (experience < 0) experience = 0;
    }

    public void restoreEnergy() {
        energy = maxEnergy;
    }

    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getSkill() { return skill; }
    public int getResilience() { return resilience; }
    public int getExperience() { return experience; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }
    public void setEnergy(int e) {
        energy = e;
        if (energy < 0) energy = 0;
        if (energy > maxEnergy) energy = maxEnergy;
    }

    @Override
    public String toString() {
        return specialization + "(" + name + ") skill:" + (skill + experience) + " res:" + resilience + " energy:" + energy + "/" + maxEnergy;
    }
}
