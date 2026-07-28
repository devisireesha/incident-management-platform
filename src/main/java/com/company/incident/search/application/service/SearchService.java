package com.company.incident.search.application.service;

import com.company.incident.incident.domain.model.Incident;
import com.company.incident.search.application.dto.response.SearchResponse;
import com.company.incident.search.application.mapper.SearchMapper;
import com.company.incident.search.domain.document.IncidentDocument;
import com.company.incident.search.domain.repository.IncidentSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;
import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final IncidentSearchRepository repository;
    private final SearchMapper mapper;
    private final ElasticsearchOperations elasticsearchOperations;


    public void indexIncident(Incident incident) {

        IncidentDocument document = mapper.toDocument(incident);
        repository.save(document);
    }

    public void indexIncidents(List<Incident> incidents) {

        List<IncidentDocument> documents = incidents.stream()
                .map(mapper::toDocument)
                .toList();

        repository.saveAll(documents);
    }

    public void deleteIncident(Incident incident) {

        repository.deleteById(incident.getId());
    }



    public List<SearchResponse> search(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(
                        QueryBuilders.multiMatch()
                                .query(keyword)
                                .fields("title", "description")
                                .build()
                                ._toQuery()
                )
                .build();

        SearchHits<IncidentDocument> hits =
                elasticsearchOperations.search(query, IncidentDocument.class);

        return hits.getSearchHits()
                .stream()
                .map(SearchHit::getContent)
                .map(mapper::toResponse)
                .toList();
    }
}