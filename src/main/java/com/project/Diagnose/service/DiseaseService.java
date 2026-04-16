package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.DiseaseDTO;
import com.project.Diagnose.entity.model.Disease;
import com.project.Diagnose.mapper.DiseaseMapper;
import com.project.Diagnose.repository.DiseaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

//UC07: Quản lý danh mục Bệnh
@Service
@RequiredArgsConstructor
public class DiseaseService {
    private final DiseaseRepository diseaseRepository;
    private final DiseaseMapper diseaseMapper;

    @Transactional
    public DiseaseDTO createDisease(DiseaseDTO request){
        Disease disease = diseaseMapper.toEntity(request);

        Disease savedDisease = diseaseRepository.save(disease);
        return diseaseMapper.toDTO(savedDisease);
    }

    public Page<DiseaseDTO> getAllDiseases(int page, int size, String keyword){
        Pageable pageable = PageRequest.of(page, size);
        Page<Disease> diseasesPage;

        if (keyword != null && !keyword.trim().isEmpty()){
            diseasesPage = diseaseRepository.findByDiseaseNameContainingIgnoreCase(keyword, pageable);
        }else{
            diseasesPage = diseaseRepository.findAll(pageable);
        }

        return diseasesPage.map(diseaseMapper::toDTO);
    }

    public DiseaseDTO getDiseaseById(Long id){
        Disease disease = diseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh lý với ID: " + id));
        return diseaseMapper.toDTO(disease);
    }

    public DiseaseDTO updateDisease(Long id, DiseaseDTO request){
        Disease existingDisease = diseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh lý với ID: " + id));
        diseaseMapper.updateEntityFromDTO(request, existingDisease);

        Disease updatedDisease = diseaseRepository.save(existingDisease);
        return diseaseMapper.toDTO(updatedDisease);
    }

    @Transactional
    public void deleteDisease(Long id){
        Disease disease = diseaseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh lý với ID: " + id));
        diseaseRepository.delete(disease);
    }

}
