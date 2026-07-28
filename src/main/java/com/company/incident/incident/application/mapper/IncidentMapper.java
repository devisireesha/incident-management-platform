package com.company.incident.incident.application.mapper;

import com.company.incident.identity.domain.model.User;
import com.company.incident.identity.domain.repository.UserRepository;
import com.company.incident.incident.application.dto.request.CreateIncidentRequest;
import com.company.incident.incident.application.dto.response.IncidentResponse;
import com.company.incident.incident.domain.model.Incident;
import com.company.incident.incident.domain.model.IncidentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;


@Component
public class IncidentMapper {



    public Incident toEntity(CreateIncidentRequest request,
                             User reportedBy,
                             User assignedTo) {

        return Incident.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority())
                .status(IncidentStatus.OPEN)
                .reportedBy(reportedBy)
                .assignedTo(assignedTo)
                .build();
    }

    public IncidentResponse toResponse(Incident incident) {

        return IncidentResponse.builder()
                .id(incident.getId())
                .title(incident.getTitle())
                .description(incident.getDescription())
                .priority(incident.getPriority())
                .status(incident.getStatus())
                .reportedBy(incident.getReportedBy().getEmail())
                .assignedTo(
                        incident.getAssignedTo() != null
                                ? incident.getAssignedTo().getEmail()
                                : null
                )
                .createdAt(incident.getCreatedAt())
                .build();
    }
}