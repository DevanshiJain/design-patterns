package org.example.service;

import org.example.model.*;
import org.example.model.enums.Category;
import org.example.model.enums.Priority;
import org.example.model.enums.TicketStatus;
import org.example.repository.AgentRepository;
import org.example.repository.TicketRepository;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class TicketService {

    private final TicketRepository ticketRepository;
    private final AssignmentService assignmentService;
    private final HistoryService historyService;
    private final AgentRepository agentRepository;

    public TicketService (TicketRepository ticketRepository,AssignmentService assignmentService,
                          HistoryService historyService,AgentRepository agentRepository){
        this.ticketRepository = ticketRepository;
        this.assignmentService = assignmentService;
        this.historyService = historyService;
        this.agentRepository = agentRepository;
    }

    public Ticket createTicket(String title, String description, Priority priority, Category category, User createdBy, List<String> attachments, Set<String> tags){
        Ticket ticket =  new Ticket(
                UUID.randomUUID().toString(),
                title, description, priority, category,
                createdBy, attachments, tags
        );

        List<Agent> agents = agentRepository.getAllAgents();
        Agent assignedAgent = assignmentService.assign(ticket,agents);
        ticket.setAssignedAgent(assignedAgent);
        historyService.addHistory(ticket,
                "Ticket created!",createdBy.getName());
        if (assignedAgent!=null){
            historyService.addHistory(ticket,"Ticket assigned to : " + assignedAgent.getName(),"SYSTEM");
        }

        ticketRepository.save(ticket);
        return ticket;
    }

    public void updateStatus(String ticketId, TicketStatus status, String updatedBy){
        Ticket ticket = ticketRepository.findById(ticketId);
        ticket.setStatus(status);
        ticket.addHistory(new TicketHistory("Status updated to : "+ status,updatedBy));
    }

    public void addComment(String ticketId, String message, String commentedBy){
        Ticket ticket = ticketRepository.findById(ticketId);
        ticket.addComment(new Comment(message,commentedBy));
        historyService.addHistory(ticket,"Comment Added",commentedBy);
    }

    public List<Ticket> filterByStatus(TicketStatus status){
        return ticketRepository.findAll()
                .stream()
                .filter(ticket -> ticket.getStatus() == status)
                .collect(Collectors.toList());
    }
}
