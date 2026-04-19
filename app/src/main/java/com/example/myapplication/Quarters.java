package com.example.myapplication;

public class Quarters extends Storage {

    public Quarters() {
        super("Quarters");
    }

    public void createCrewMember(CrewMember cm) {
        cm.restoreEnergy();
        addCrewMember(cm);
    }

    public void restoreEnergy(CrewMember cm) {
        cm.restoreEnergy();
    }
}
