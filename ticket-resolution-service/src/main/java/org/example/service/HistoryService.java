package org.example.service;

import org.example.model.Ticket;
import org.example.model.TicketHistory;

public class HistoryService {
    public void addHistory(Ticket ticket, String action, String performedBy){
        ticket.addHistory(new TicketHistory(action, performedBy));
    }
}
