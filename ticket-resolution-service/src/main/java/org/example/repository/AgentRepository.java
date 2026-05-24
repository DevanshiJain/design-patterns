package org.example.repository;

import org.example.model.Agent;

import java.util.ArrayList;
import java.util.List;

public class AgentRepository {
    private final List<Agent> agents = new ArrayList<>();
    public void addAgent(Agent agent){
        agents.add(agent);
    }

    public List<Agent> getAllAgents(){
        return agents;
    }
}
