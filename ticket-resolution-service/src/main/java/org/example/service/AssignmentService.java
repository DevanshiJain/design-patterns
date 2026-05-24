package org.example.service;

import org.example.model.Agent;
import org.example.model.Ticket;
import org.example.strategy.AssignmentStrategy;

import java.util.List;

public class AssignmentService {

    private final AssignmentStrategy strategy;

    public AssignmentService(AssignmentStrategy strategy){
        this.strategy = strategy;
    }

    public Agent assign(Ticket ticket, List<Agent> agents){
        return this.strategy.assign(ticket,agents);
    }
}
