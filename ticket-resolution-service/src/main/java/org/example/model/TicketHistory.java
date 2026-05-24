package org.example.model;

import java.time.LocalDateTime;

public class TicketHistory {
    private final String action;
    private final String performedBy;
    private final LocalDateTime timestamp;
    public TicketHistory(String action,String performedBy){
        this.action = action;
        this.performedBy = performedBy;
        this.timestamp = LocalDateTime.now();
    }

    public String getAction() {
        return action;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
