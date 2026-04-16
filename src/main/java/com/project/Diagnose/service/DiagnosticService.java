package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.*;
import com.project.Diagnose.entity.model.*;
import com.project.Diagnose.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DiagnosticService {

    private final UserRepository userRepository;
    private final SymptomRepository symptomRepository;
    private final DiseaseRepository diseaseRepository;
    private final DiagnosticSessionRepository sessionRepository;
    private final SessionSymptomRepository sessionSymptomRepository;
    private final DiagnosisResultRepository resultRepository;

    // URL của máy chủ AI Python
    private final String PYTHON_API_URL = "http://localhost:5000/api/ai-chat";

    @Transactional
    public DiagnosticResponseDTO performDiagnosis(String username, DiagnosticRequestDTO request) {

        // 1. Xác thực người dùng
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        // 2. Khởi tạo Phiên khám (DiagnosticSession)
        DiagnosticSession session = new DiagnosticSession();
        session.setUser(user);
        session.setStatus("COMPLETED");
        session = sessionRepository.save(session);

        // 3. Lưu danh sách triệu chứng đầu vào
        for (SymptomInputDTO input : request.getSelectedSymptoms()) {
            Symptom symptom = symptomRepository.findById(input.getSymptomId())
                    .orElseThrow(() -> new RuntimeException("Triệu chứng không tồn tại với ID: " + input.getSymptomId()));

            SessionSymptom sessionSymptom = new SessionSymptom();
            sessionSymptom.setDiagnosticSession(session); // Chuẩn tên biến Entity của bạn
            sessionSymptom.setSymptom(symptom);
            sessionSymptom.setDurationDays(input.getDurationDays());
            sessionSymptom.setSeverityLevel(input.getSeverityLevel());
            sessionSymptomRepository.save(sessionSymptom);
        }

        // 4. Giao tiếp với Python AI để lấy kết quả
        List<PythonResponseDTO> pythonResults = callPythonService(request);

        // 5. Đối chiếu kết quả với DB và lưu xuống
        List<ResultResponseDTO> finalResults = new ArrayList<>();

        for (PythonResponseDTO pyResult : pythonResults) {
            Disease disease = diseaseRepository.findByDiseaseCode(pyResult.getDiseaseCode())
                    .orElseThrow(() -> new RuntimeException("Máy chủ AI trả về mã bệnh không xác định: " + pyResult.getDiseaseCode()));

            // Lưu kết quả chẩn đoán
            DiagnosisResult result = new DiagnosisResult();
            result.setDiagnosticSession(session); // Chuẩn tên biến Entity của bạn
            result.setDisease(disease);
            result.setProbabilityPercentage(pyResult.getProbability());
            resultRepository.save(result);

            // Gói vào DTO để trả về Frontend
            finalResults.add(new ResultResponseDTO(
                    disease.getDiseaseName(),
                    pyResult.getProbability(),
                    disease.getTreatmentAdvice()
            ));
        }

        // 6. Hoàn tất trả về
        return new DiagnosticResponseDTO(session.getId(), finalResults);
    }

    // Hàm gọi HTTP Post sang Python
    private List<PythonResponseDTO> callPythonService(DiagnosticRequestDTO request) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<PythonResponseDTO[]> response = restTemplate.postForEntity(
                    PYTHON_API_URL,
                    request,
                    PythonResponseDTO[].class
            );
            return List.of(response.getBody());
        } catch (Exception e) {
            // Mở comment khối code dưới đây nếu server Python chưa bật để test bằng Postman:
            /*
            PythonResponseDTO mockResult = new PythonResponseDTO();
            mockResult.setDiseaseCode("J00"); // Lưu ý: Database phải có bệnh mang mã "J00"
            mockResult.setProbability(85.5f);
            return List.of(mockResult);
            */
            throw new RuntimeException("Lỗi kết nối với máy chủ AI (Python): " + e.getMessage());
        }
    }
}
