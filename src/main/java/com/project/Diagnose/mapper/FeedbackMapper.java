package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.FeedbackResponseDTO;
import com.project.Diagnose.entity.model.Feedback;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FeedbackMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.username", target = "username")
    @Mapping(source = "diagnosticSession.id", target = "sessionId") // Tự động xử lý an toàn nếu session bị null
    FeedbackResponseDTO toDTO(Feedback feedback);
}