package com.company.incident.comment.application.service;

import com.company.incident.comment.application.dto.request.CreateCommentRequest;
import com.company.incident.comment.application.dto.response.CommentResponse;
import com.company.incident.comment.application.mapper.CommentMapper;
import com.company.incident.comment.domain.model.Comment;
import com.company.incident.comment.domain.repository.CommentRepository;
import com.company.incident.identity.domain.model.User;
import com.company.incident.identity.domain.repository.UserRepository;
import com.company.incident.incident.domain.model.Incident;
import com.company.incident.incident.domain.repository.IncidentRepository;
import com.company.incident.incident.exception.IncidentNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor

public class CommentService {

    private final CommentRepository commentRepository;
    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Transactional
    public CommentResponse createComment(
            UUID incidentId,
            CreateCommentRequest request) {

        Incident incident = incidentRepository
                .findByIdAndActiveTrue(incidentId)
                .orElseThrow(() ->
                        new IncidentNotFoundException(incidentId));

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User author = userRepository.findByEmail(email)
                .orElseThrow();

        Comment comment = commentMapper.toEntity(
                request.getMessage(),
                incident,
                author
        );

        return commentMapper.toResponse(
                commentRepository.save(comment)
        );
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> getComments(UUID incidentId) {

        return commentRepository
                .findByIncidentIdOrderByCreatedAtAsc(incidentId)
                .stream()
                .map(commentMapper::toResponse)
                .toList();
    }
}