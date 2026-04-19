package com.example.myapplication;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Storage implements Serializable {
    private static final long serialVersionUID = 1L;

    protected HashMap<Integer, CrewMember> members;
    protected String name;

    public Storage(String name) {
        this.name = name;
        this.members = new HashMap<>();
    }

    public void addCrewMember(CrewMember cm) {
        members.put(cm.getId(), cm);
    }

    public CrewMember getCrewMember(int id) {
        return members.get(id);
    }

    public void removeCrewMember(int id) {
        members.remove(id);
    }

    public ArrayList<CrewMember> listCrewMembers() {
        return new ArrayList<>(members.values());
    }

    public int getCount() {
        return members.size();
    }

    public String getName() {
        return name;
    }
}
