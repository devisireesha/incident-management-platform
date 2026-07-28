package com.company.incident.incident.application.specification;

import com.company.incident.incident.domain.model.Incident;
import com.company.incident.incident.domain.model.IncidentPriority;
import com.company.incident.incident.domain.model.IncidentStatus;
import org.springframework.data.jpa.domain.Specification;

public class IncidentSpecification {

    public static Specification<Incident> hasStatus(
            IncidentStatus status) {

        return (root, query, cb) ->
                status == null
                        ? null
                        : cb.equal(root.get("status"), status);
    }

    public static Specification<Incident> hasPriority(
            IncidentPriority priority) {

        return (root, query, cb) ->
                priority == null
                        ? null
                        : cb.equal(root.get("priority"), priority);
    }

    public static Specification<Incident> hasTitle(
            String title) {

        return (root, query, cb) ->
                title == null || title.isBlank()
                        ? null
                        : cb.like(
                        cb.lower(root.get("title")),
                        "%" + title.toLowerCase() + "%");
    }

    public static Specification<Incident> isActive() {

        return (root, query, cb) ->
                cb.isTrue(root.get("active"));
    }
}