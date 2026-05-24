package org.example.strategy;

import org.example.model.Agent;
import org.example.model.Ticket;

import java.util.List;

public class CategoryBasedAssignmentStrategy implements AssignmentStrategy{

    @Override
    public Agent assign(Ticket ticket, List<Agent> agents){
        for (Agent agent : agents){
            if(agent.getExpertise().contains(ticket.getCategory())){
                return agent;
            }
        }
        return null;
    }

}
