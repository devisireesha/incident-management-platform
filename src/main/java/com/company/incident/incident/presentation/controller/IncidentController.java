package com.company.incident.incident.presentation.controller;

import com.company.incident.incident.application.dto.request.CreateIncidentRequest;
import com.company.incident.incident.application.dto.request.UpdateIncidentRequest;
import com.company.incident.incident.application.dto.request.UpdateIncidentStatusRequest;
import com.company.incident.incident.application.dto.response.IncidentResponse;
import com.company.incident.incident.application.service.IncidentService;
import com.company.incident.incident.domain.model.IncidentPriority;
import com.company.incident.incident.domain.model.IncidentStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @PostMapping
    public ResponseEntity<IncidentResponse> createIncident(
            @Valid @RequestBody CreateIncidentRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(incidentService.createIncident(request));
    }


//    @GetMapping("/{id}")
//    public ResponseEntity<IncidentResponse> getIncidentById(
//            @PathVariable UUID id) {
//        System.out.println("Controller reached: " + id);
//
//        IncidentResponse response = incidentService.getIncidentById(id);
//
//        return ResponseEntity.ok(response);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentResponse> getIncidentById(@PathVariable UUID id) {

        IncidentResponse response = incidentService.getIncidentById(id);

        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<IncidentResponse> updateIncident(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateIncidentRequest request) {

        return ResponseEntity.ok(
                incidentService.updateIncident(id, request)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<IncidentResponse> updateIncidentStatus(
            @PathVariable UUID id,
            @RequestBody UpdateIncidentStatusRequest request) {

        IncidentResponse response =
                incidentService.updateIncidentStatus(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncident(
            @PathVariable UUID id) {

        incidentService.deleteIncident(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<IncidentResponse>> getAllIncidents(

            @RequestParam(required = false)
            IncidentStatus status,

            @RequestParam(required = false)
            IncidentPriority priority,

            @RequestParam(required = false)
            String title,

            Pageable pageable) {

        return ResponseEntity.ok(
                incidentService.getAllIncidents(
                        status,
                        priority,
                        title,
                        pageable
                )
        );
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<IncidentResponse>> createBulkIncidents(
            @RequestBody List<CreateIncidentRequest> requests) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(incidentService.createBulkIncidents(requests));
    }
}