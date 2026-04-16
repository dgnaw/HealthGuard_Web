package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.SymptomDTO;
import com.project.Diagnose.entity.dto.WeightRuleDTO;
import com.project.Diagnose.entity.model.Symptom;
import com.project.Diagnose.service.DiseaseService;
import com.project.Diagnose.service.SymptomService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/symptom")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SymptomController {
    private final SymptomService symptomService;

    @PostMapping
    public ResponseEntity<SymptomDTO> createSymptom(@RequestBody SymptomDTO request){
        SymptomDTO createdSymptom = symptomService.createSymptom(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<SymptomDTO>> getAllSymptoms(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword
    ){
        Page<SymptomDTO> symptomDTOS = symptomService.getAllSymptoms(page, size, keyword);
        return ResponseEntity.ok(symptomDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SymptomDTO> getSymptomById(@PathVariable Long id){
        SymptomDTO symptomDTO = symptomService.getSymptomById(id);
        return ResponseEntity.ok(symptomDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SymptomDTO> updateSymptom(@PathVariable Long id, @RequestBody SymptomDTO request){
        SymptomDTO updatedSymptom = symptomService.updateSymptom(id, request);
        return ResponseEntity.ok(updatedSymptom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSymptom(@PathVariable Long id){
        symptomService.deleteSymptom(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/weights")
    public ResponseEntity<String> assignWeight(@RequestBody WeightRuleDTO rule){
        symptomService.assignWeightScore(rule);
        return ResponseEntity.ok("Đã thiết lập trọng số thành công!");
    }

    @GetMapping("/weights/disease/{diseaseId}")
    public ResponseEntity<List<WeightRuleDTO>> getWeightsByDisease(@PathVariable Long diseaseId){
        List<WeightRuleDTO> weights = symptomService.getSymptomsByDisease(diseaseId);
        return ResponseEntity.ok(weights);
    }
}
