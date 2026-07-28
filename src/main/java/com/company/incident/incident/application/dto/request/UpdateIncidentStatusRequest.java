package com.company.incident.incident.application.dto.request;

import com.company.incident.incident.domain.model.IncidentStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateIncidentStatusRequest {

    private IncidentStatus status;
}