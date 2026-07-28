package com.company.incident.search.domain.document;

import com.company.incident.incident.domain.model.IncidentPriority;
import com.company.incident.incident.domain.model.IncidentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "incidents")
public class IncidentDocument {

    @Id
    private UUID id;

    private String title;

    private String description;

    private IncidentPriority priority;

    private IncidentStatus status;

    private String reportedBy;

    private String assignedTo;

    private OffsetDateTime createdAt;
}