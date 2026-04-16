package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.DiseaseDTO;
import com.project.Diagnose.entity.dto.SymptomDTO;
import com.project.Diagnose.entity.dto.WeightRuleDTO;
import com.project.Diagnose.entity.model.Disease;
import com.project.Diagnose.entity.model.DiseaseSymptom;
import com.project.Diagnose.entity.model.Symptom;
import com.project.Diagnose.mapper.SymptomMapper;
import com.project.Diagnose.repository.DiseaseRepository;
import com.project.Diagnose.repository.DiseaseSymptomRepository;
import com.project.Diagnose.repository.SymptomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


// UC08: Quản lý triệu chứng và trọng số
@Service
@RequiredArgsConstructor
public class SymptomService {
    private final SymptomRepository symptomRepository;
    private final SymptomMapper symptomMapper;
    private final DiseaseSymptomRepository diseaseSymptomRepository;
    private final DiseaseRepository diseaseRepository;

    @Transactional
    public SymptomDTO createSymptom(SymptomDTO request){
        Symptom symptom = symptomMapper.toEntity(request);

        Symptom savedSymptom = symptomRepository.save(symptom);
        return symptomMapper.toDTO(savedSymptom);
    }

    public SymptomDTO getSymptomById(Long id){
        Symptom symptom = symptomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy triệu chứng có ID: " + id));
        return symptomMapper.toDTO(symptom);
    }

    public Page<SymptomDTO> getAllSymptoms(int page, int size, String keyword){
        Pageable pageable = PageRequest.of(page, size);
        Page<Symptom> symptomPage;

        if (keyword != null && !keyword.trim().isEmpty()){
            symptomPage = symptomRepository.findBySymptomNameContainingIgnoringCase(keyword, pageable);
        }else{
            symptomPage = symptomRepository.findAll(pageable);
        }
        return symptomPage.map(symptomMapper::toDTO);
    }

    public SymptomDTO updateSymptom(Long id, SymptomDTO request){
        Symptom existingSymptom = symptomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy triệu chứng có ID: " + id));
        symptomMapper.updateEntityFromDTO(request, existingSymptom);

        Symptom updatedSymptom = symptomRepository.save(existingSymptom);
        return symptomMapper.toDTO(updatedSymptom);
    }

    @Transactional
    public void deleteSymptom(Long id){
        Symptom symptom = symptomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy triệu chứng có ID: " + id));
        symptomRepository.delete(symptom);
    }

    // Hàm gắn triệu chứng vào bệnh và lưu trọng số
    @Transactional
    public void assignWeightScore(WeightRuleDTO rule){
        // Tìm bệnh
        Disease disease = diseaseRepository.findById(rule.getDiseaseId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh với ID: " + rule.getDiseaseId()));
        // Tìm triệu chứng
        Symptom symptom = symptomRepository.findById(rule.getSymptomId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy triệu chứng với ID: " + rule.getSymptomId()));
        // Kiểm tra xem luật này đã có trong DB chưa
        DiseaseSymptom diseaseSymptom = diseaseSymptomRepository.findByDiseaseIdAndSymptomId(rule.getDiseaseId(), rule.getSymptomId())
                .orElse(new DiseaseSymptom()); // nếu chưa có thì tạo mới object rỗng

        //Gán dữ liệu và lưu lại
        diseaseSymptom.setDisease(disease);
        diseaseSymptom.setSymptom(symptom);
        diseaseSymptom.setWeightScore(rule.getWeightScore());
        diseaseSymptomRepository.save(diseaseSymptom);
    }

    // Lấy danh sách triệu chứng cùng trọng số
    public List<WeightRuleDTO> getSymptomsByDisease(Long diseaseId){
        List<DiseaseSymptom> diseaseSymptoms = diseaseSymptomRepository.findByDiseaseId(diseaseId);

        List<WeightRuleDTO> resultList = new ArrayList<>();
        for (DiseaseSymptom ds : diseaseSymptoms){
            WeightRuleDTO dto = new WeightRuleDTO();
            dto.setDiseaseId(ds.getDisease().getId());
            dto.setSymptomId(ds.getSymptom().getId());
            dto.setWeightScore(ds.getWeightScore());
            resultList.add(dto);
        }
        return resultList;
    }
}
