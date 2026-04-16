package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.PatientProfileDTO;
import com.project.Diagnose.entity.model.Patient;
import com.project.Diagnose.mapper.PatientMapper;
import com.project.Diagnose.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

//UC02: Quản lý hồ sơ y tế
@Service
@AllArgsConstructor
public class PatientProfileService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientProfileDTO getMyProfile(String username){
        Patient myProfile = patientRepository.findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ bệnh của ngưòi dùng: " + username));

        return patientMapper.toDTO(myProfile);
    }

    @Transactional
    public PatientProfileDTO updateProfile(PatientProfileDTO request, String username){
        Patient existingPatient = patientRepository.findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ bệnh của ngưòi dùng: " + username));

        patientMapper.updateEntityFromDTO(request, existingPatient);
        Patient updatedPatient = patientRepository.save(existingPatient);
        return patientMapper.toDTO(updatedPatient);


    }
}
