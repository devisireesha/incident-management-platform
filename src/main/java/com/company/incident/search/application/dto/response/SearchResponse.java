package com.company.incident.search.application.dto.response;

import com.company.incident.incident.domain.model.IncidentPriority;
import com.company.incident.incident.domain.model.IncidentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
public class SearchResponse {

    private UUID id;

    private String title;

    private String description;

    private IncidentPriority priority;

    private IncidentStatus status;

    private String reportedBy;

    private String assignedTo;

    private OffsetDateTime createdAt;
}