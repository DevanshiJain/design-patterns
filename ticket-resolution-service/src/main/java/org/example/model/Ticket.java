package org.example.model;

import org.example.model.enums.Category;
import org.example.model.enums.Priority;
import org.example.model.enums.TicketStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Ticket {
    private final String id;
    private final String title;
    private final String description;
    private final Priority priority;
    private final Category category;
    private final User createdBy;
    private TicketStatus status;
    private Agent assignedAgent;
    private final List<Comment> comments;
    private final List<TicketHistory> history;
    private final List<String> attachments;
    private final Set<String> tags;

    public Ticket(String id,String title,String description,Priority priority,Category category,User createdBy,List<String> attachments,Set<String> tags){
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.category = category;
        this.createdBy = createdBy;
        this.attachments = attachments;
        this.tags = tags;
        this.status = TicketStatus.OPEN;
        this.comments = new ArrayList<>();
        this.history = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public Category getCategory() {
        return category;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public Agent getAssignedAgent() {
        return assignedAgent;
    }

    public void setAssignedAgent(Agent assignedAgent) {
        this.assignedAgent = assignedAgent;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public List<TicketHistory> getHistory() {
        return history;
    }

    public List<String> getAttachments() {
        return attachments;
    }

    public Set<String> getTags() {
        return tags;
    }

    public void addHistory(TicketHistory historyItem){
        this.history.add(historyItem);
    }

    public void addComment(Comment comment){
        this.comments.add(comment);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", priority=" + priority +
                ", category=" + category +
                ", status=" + status +
                '}';
    }
}
