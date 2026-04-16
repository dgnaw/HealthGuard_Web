package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.DiagnosticRequestDTO;
import com.project.Diagnose.entity.dto.DiagnosticResponseDTO;
import com.project.Diagnose.service.DiagnosticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/patient/diagnose")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class DiagnosticController {

    private final DiagnosticService diagnosticService;

    @PostMapping
    public ResponseEntity<DiagnosticResponseDTO> runDiagnosis(
            Principal principal,
            @RequestBody DiagnosticRequestDTO request) {

        String username = principal.getName();
        DiagnosticResponseDTO result = diagnosticService.performDiagnosis(username, request);
        return ResponseEntity.ok(result);
    }
}