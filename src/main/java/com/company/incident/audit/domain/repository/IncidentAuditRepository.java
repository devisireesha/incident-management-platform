package com.company.incident.audit.domain.repository;

import com.company.incident.audit.domain.model.IncidentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface IncidentAuditRepository
        extends JpaRepository<IncidentAudit, UUID> {

    List<IncidentAudit> findByIncidentIdOrderByCreatedAtDesc(UUID incidentId);
}
