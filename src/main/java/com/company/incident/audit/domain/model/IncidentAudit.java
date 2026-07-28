package com.company.incident.audit.domain.model;

import com.company.incident.identity.domain.model.User;
import com.company.incident.incident.domain.model.Incident;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "incident_audit")
public class IncidentAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Incident incident;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by")
    private User changedBy;

    private String action;

    private String oldValue;

    private String newValue;

    private OffsetDateTime createdAt;
}

