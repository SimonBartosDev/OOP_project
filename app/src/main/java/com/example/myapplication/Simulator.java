package com.example.myapplication;

import java.util.ArrayList;

public class Simulator extends Storage {

    public Simulator() {
        super("Simulator");
    }

    public void trainSelected(ArrayList<CrewMember> selected) {
        for (CrewMember cm : selected) {
            cm.gainExperience(1);
            cm.trainingSessions++;
        }
    }
}
