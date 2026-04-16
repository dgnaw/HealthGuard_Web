package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.DiseaseDTO;
import com.project.Diagnose.service.DiseaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/admin/disease")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class DiseaseController {
    private final DiseaseService diseaseService;

    @PostMapping
    public ResponseEntity<DiseaseDTO> createDisease(@RequestBody DiseaseDTO request){
        DiseaseDTO createdDisease = diseaseService.createDisease(request);
        return new ResponseEntity<>(createdDisease, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<DiseaseDTO>> getAllDiseases(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword){
        Page<DiseaseDTO> diseasePage = diseaseService.getAllDiseases(page, size, keyword);
        return ResponseEntity.ok(diseasePage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiseaseDTO> getDiseaseById(@PathVariable Long id){
        DiseaseDTO disease = diseaseService.getDiseaseById(id);
        return ResponseEntity.ok(disease);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DiseaseDTO> updateDisease(
            @PathVariable Long id,
            @RequestBody DiseaseDTO request
    ){
        DiseaseDTO updatedDisease = diseaseService.updateDisease(id, request);
        return ResponseEntity.ok(updatedDisease);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisease(@PathVariable Long id){
        diseaseService.deleteDisease(id);
        return ResponseEntity.noContent().build();
    }



}
