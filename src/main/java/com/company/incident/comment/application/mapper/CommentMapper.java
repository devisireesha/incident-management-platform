package com.company.incident.comment.application.mapper;

import com.company.incident.comment.application.dto.response.CommentResponse;
import com.company.incident.comment.domain.model.Comment;
import com.company.incident.identity.domain.model.User;
import com.company.incident.incident.domain.model.Incident;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {

    public Comment toEntity(
            String message,
            Incident incident,
            User author) {

        return Comment.builder()
                .message(message)
                .incident(incident)
                .author(author)
                .build();
    }

    public CommentResponse toResponse(Comment comment) {

        return CommentResponse.builder()
                .id(comment.getId())
                .message(comment.getMessage())
                .author(comment.getAuthor().getEmail())
                .createdAt(comment.getCreatedAt())
                .build();
    }

}