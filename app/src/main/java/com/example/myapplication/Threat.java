package com.example.myapplication;

import java.io.Serializable;

public class Threat implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int skill;
    private int resilience;
    private int energy;
    private int maxEnergy;

    public Threat(String name, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
    }

    public int attack() {
        return skill;
    }

    public void defend(int attackPower) {
        int dmg = Math.max(0, attackPower - resilience);
        energy = Math.max(0, energy - dmg);
    }

    public boolean isDefeated() {
        return energy <= 0;
    }

    public String getName() { return name; }
    public int getSkill() { return skill; }
    public int getResilience() { return resilience; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }

    @Override
    public String toString() {
        return name + " (skill:" + skill + " res:" + resilience + " energy:" + energy + "/" + maxEnergy + ")";
    }
}
