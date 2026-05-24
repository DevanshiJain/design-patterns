package org.example.model;

import java.time.LocalDateTime;

public class Comment {
    private final String comment;
    private final String commentedBy;
    private final LocalDateTime timestamp;
    public Comment(String comment,String commentedBy){
        this.comment = comment;
        this.commentedBy = commentedBy;
        this.timestamp = LocalDateTime.now();
    }

    public String getComment() {
        return comment;
    }

    public String getCommentedBy() {
        return commentedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
