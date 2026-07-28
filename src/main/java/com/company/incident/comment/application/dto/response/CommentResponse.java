package com.company.incident.comment.application.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Builder
public class CommentResponse {

    private UUID id;

    private String message;

    private String author;

    private OffsetDateTime createdAt;

}