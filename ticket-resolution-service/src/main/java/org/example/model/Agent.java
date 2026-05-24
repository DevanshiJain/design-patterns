package org.example.model;

import org.example.model.enums.Category;

import java.util.Set;

public class Agent extends User{

    private final Set<Category> expertise;
    public Agent(String id, String name, Set<Category> expertise){
        super(id,name);
        this.expertise = expertise;
    }

    public Set<Category> getExpertise() {
        return expertise;
    }
}
