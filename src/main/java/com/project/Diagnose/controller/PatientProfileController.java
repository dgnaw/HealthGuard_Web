package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.PatientProfileDTO;
import com.project.Diagnose.service.PatientProfileService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/patient/profile")
public class PatientProfileController {
    private final PatientProfileService patientProfileService;

    @GetMapping
    public ResponseEntity<PatientProfileDTO> getMyProfile(Principal principal){
        String currentUsername = principal.getName();
        return ResponseEntity.ok(patientProfileService.getMyProfile(currentUsername));
    }

    @PutMapping
    public ResponseEntity<PatientProfileDTO> updateProfile(
            Principal principal,
            @RequestBody PatientProfileDTO request
    ){
        String currentUsername = principal.getName();
        PatientProfileDTO updatedProfile = patientProfileService.updateProfile(request, currentUsername);
        return ResponseEntity.ok(updatedProfile);
    }
}
