package org.example.repository;

import org.example.model.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicketRepository {
    private final Map<String, Ticket> ticketMap = new HashMap<>();
    public void save(Ticket ticket){
        ticketMap.put(ticket.getId(),ticket);
    }

    public Ticket findById(String id){
        return ticketMap.get(id);
    }

    public List<Ticket> findAll(){
        return new ArrayList<>(ticketMap.values());
    }

}
