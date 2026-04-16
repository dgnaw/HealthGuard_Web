package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.FeedbackRequestDTO;
import com.project.Diagnose.entity.dto.FeedbackResponseDTO;
import com.project.Diagnose.service.PatientFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@RestController
@RequestMapping("/api/patient/feedbacks")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class PatientFeedbackController {

    private final PatientFeedbackService feedbackService;

    // Endpoint: POST /api/patient/feedbacks
    @PostMapping
    public ResponseEntity<FeedbackResponseDTO> submitFeedback(
            Principal principal,
            @RequestBody FeedbackRequestDTO request) {

        String username = principal.getName();
        FeedbackResponseDTO result = feedbackService.submitFeedback(username, request);

        return ResponseEntity.ok(result);
    }
}
