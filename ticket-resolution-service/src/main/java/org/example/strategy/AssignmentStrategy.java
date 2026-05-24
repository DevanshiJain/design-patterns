package org.example.strategy;

import org.example.model.Agent;
import org.example.model.Ticket;

import java.util.List;

public interface AssignmentStrategy {
    Agent assign(Ticket ticket, List<Agent> agents);
}
