package org.example;

import org.example.model.Agent;
import org.example.model.Ticket;
import org.example.model.TicketHistory;
import org.example.model.User;
import org.example.model.enums.Category;
import org.example.model.enums.Priority;
import org.example.model.enums.TicketStatus;
import org.example.repository.AgentRepository;
import org.example.repository.TicketRepository;
import org.example.service.AssignmentService;
import org.example.service.HistoryService;
import org.example.service.TicketService;
import org.example.strategy.RoundRobinAssignmentStrategy;

import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Ticket Resolution System!");

        TicketRepository ticketRepository = new TicketRepository();
        AgentRepository agentRepository = new AgentRepository();

        Agent agent1 = new Agent("A1","Agent 1", Set.of(Category.TECHNICAL));
        Agent agent2 = new Agent("A2","Agent 2", Set.of(Category.BILING));

        agentRepository.addAgent(agent1);
        agentRepository.addAgent(agent2);

        AssignmentService assignmentService = new AssignmentService(new RoundRobinAssignmentStrategy());
        HistoryService historyService = new HistoryService();
        TicketService ticketService = new TicketService(ticketRepository, assignmentService, historyService, agentRepository);
        User user = new User("U1","User1");
        Ticket ticket = ticketService.createTicket("Title1","First ticket", Priority.MEDIUM,
                Category.BILING,user, List.of("s3://screenshot.png"),
                Set.of("login", "crash"));
        System.out.println(ticket);
        ticketService.updateStatus(ticket.getId(), TicketStatus.IN_PROGRESS,"John");
        ticketService.addComment(ticket.getId(), "Investigating logs", "John");
        ticketService.updateStatus(ticket.getId(), TicketStatus.RESOLVED, "Jonny");
        System.out.println("History : ");
        for (TicketHistory hist : ticket.getHistory()){
            System.out.println(hist.getTimestamp() + " : " + hist.getAction());
        }
        System.out.println(ticket);
    }
}