package com.company.incident.incident.application.service;
import com.company.incident.incident.application.dto.request.UpdateIncidentRequest;
import com.company.incident.incident.application.dto.request.UpdateIncidentStatusRequest;
import com.company.incident.incident.domain.model.IncidentPriority;
import com.company.incident.incident.domain.model.IncidentStatus;
import com.company.incident.incident.exception.IncidentNotFoundException;
import com.company.incident.search.application.service.SearchService;
import com.company.incident.shared.cache.CacheNames;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.company.incident.identity.domain.model.User;
import com.company.incident.identity.domain.repository.UserRepository;
import com.company.incident.incident.application.dto.request.CreateIncidentRequest;
import com.company.incident.incident.application.dto.response.IncidentResponse;
import com.company.incident.incident.application.mapper.IncidentMapper;
import com.company.incident.incident.domain.model.Incident;
import com.company.incident.incident.domain.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static com.company.incident.incident.application.specification.IncidentSpecification.*;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final SearchService searchService;

    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;

    private final IncidentMapper incidentMapper;


    private final MeterRegistry meterRegistry;



    public IncidentResponse createIncident(CreateIncidentRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User reportedBy = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User assignedTo = null;

        if (request.getAssignedToEmail() != null) {
            assignedTo = userRepository.findByEmail(request.getAssignedToEmail())
                    .orElseThrow(() -> new RuntimeException("Assigned user not found"));
        }

        Incident incident = incidentMapper.toEntity(
                request,
                reportedBy,
                assignedTo
        );

        incident = incidentRepository.save(incident);
        searchService.indexIncident(incident);

        meterRegistry.counter(
                "incidents",
                "priority", incident.getPriority().name()
        ).increment();


        return incidentMapper.toResponse(incident);
    }

    @Transactional
    public List<IncidentResponse> createBulkIncidents(
            List<CreateIncidentRequest> requests) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User reportedBy = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));

        List<Incident> incidents = requests.stream()
                .map(request -> {

                                Incident incident = incidentMapper.toEntity(
                                        request,
                                        reportedBy,
                                        null
                                );

                                incident.setActive(true);
                                incident.setCreatedAt(OffsetDateTime.now());
                                incident.setUpdatedAt(OffsetDateTime.now());

                                return incident;
                            })
                            .toList();

                    List<Incident> savedIncidents = incidentRepository.saveAll(incidents);
                    searchService.indexIncidents(savedIncidents);

        savedIncidents.forEach(incident ->
                meterRegistry.counter(
                        "incidents",
                        "priority", incident.getPriority().name()
                ).increment()
        );

                    return savedIncidents.stream()
                            .map(incidentMapper::toResponse)
                            .toList();
                }

    @Cacheable(
            value = CacheNames.INCIDENTS,
            key = "#id"
    )
    @Transactional(readOnly = true)
    public IncidentResponse getIncidentById(UUID id) {

        System.out.println("Fetching from PostgreSQL...");

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        return incidentMapper.toResponse(incident);
    }

    @CachePut(cacheNames = CacheNames.INCIDENTS, key = "#id")
    @Transactional
    public IncidentResponse updateIncident(
            UUID id,
            UpdateIncidentRequest request) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        incident.setTitle(request.getTitle());
        incident.setDescription(request.getDescription());
        incident.setPriority(request.getPriority());

        if (request.getAssignedToEmail() != null) {

            User assignee = userRepository.findByEmail(request.getAssignedToEmail())
                    .orElseThrow(() ->
                            new RuntimeException("Assigned user not found"));

            incident.setAssignedTo(assignee);
        }

        Incident updatedIncident = incidentRepository.save(incident);
        searchService.indexIncident(updatedIncident);

        return incidentMapper.toResponse(updatedIncident);
    }

    @CacheEvict(
            cacheNames = CacheNames.INCIDENTS,
            key = "#id"
    )
    public IncidentResponse updateIncidentStatus(
            UUID id,
            UpdateIncidentStatusRequest request) {

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        incident.setStatus(request.getStatus());

        Incident updated = incidentRepository.save(incident);

        return incidentMapper.toResponse(updated);
    }

    @CacheEvict(
            cacheNames = CacheNames.INCIDENTS,
            key = "#id"
    )
    public void deleteIncident(UUID id) {

        Incident incident = incidentRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        incident.setActive(false);

        incidentRepository.save(incident);
        searchService.deleteIncident(incident);
    }
    public Page<IncidentResponse> getAllIncidents(
            IncidentStatus status,
            IncidentPriority priority,
            String title,
            Pageable pageable){

            Specification<Incident> specification =
                    Specification.where(isActive())
                            .and(hasStatus(status))
                            .and(hasPriority(priority))
                            .and(hasTitle(title));

            return incidentRepository
                    .findAll(specification, pageable)
                    .map(incidentMapper::toResponse);
        }
}