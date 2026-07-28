package com.company.incident.search.application.mapper;

import com.company.incident.incident.domain.model.Incident;
import com.company.incident.search.application.dto.response.SearchResponse;
import com.company.incident.search.domain.document.IncidentDocument;
import org.springframework.stereotype.Component;

@Component
public class SearchMapper {

    public IncidentDocument toDocument(Incident incident) {

        return IncidentDocument.builder()
                .id(incident.getId())
                .title(incident.getTitle())
                .description(incident.getDescription())
                .priority(incident.getPriority())
                .status(incident.getStatus())
                .reportedBy(
                        incident.getReportedBy() != null
                                ? incident.getReportedBy().getEmail()
                                : null
                )
                .assignedTo(
                        incident.getAssignedTo() != null
                                ? incident.getAssignedTo().getEmail()
                                : null
                )
                .createdAt(incident.getCreatedAt())
                .build();
    }

    public SearchResponse toResponse(IncidentDocument document) {

        return SearchResponse.builder()
                .id(document.getId())
                .title(document.getTitle())
                .description(document.getDescription())
                .priority(document.getPriority())
                .status(document.getStatus())
                .reportedBy(document.getReportedBy())
                .assignedTo(document.getAssignedTo())
                .createdAt(document.getCreatedAt())
                .build();
    }
}