package org.example.strategy;

import org.example.model.Agent;
import org.example.model.Ticket;

import java.util.List;

public class RoundRobinAssignmentStrategy implements AssignmentStrategy{

    private int index = 0;
    @Override
    public Agent assign(Ticket ticket, List<Agent> agents){
        if(agents.isEmpty()){
            return null;
        }
        Agent agent = agents.get(index);
        index = (index + 1) % agents.size();
        return agent;
    }
}
