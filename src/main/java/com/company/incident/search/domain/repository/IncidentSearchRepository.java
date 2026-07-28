package com.company.incident.search.domain.repository;

import com.company.incident.search.domain.document.IncidentDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.UUID;

public interface IncidentSearchRepository
        extends ElasticsearchRepository<IncidentDocument, UUID> {
}