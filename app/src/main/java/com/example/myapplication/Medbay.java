package com.example.myapplication;

public class Medbay extends Storage {

    public Medbay() {
        super("Medbay");
    }

    public void discharge(CrewMember cm, Quarters quarters) {
        removeCrewMember(cm.getId());
        cm.restoreEnergy();
        quarters.addCrewMember(cm);
    }
}
