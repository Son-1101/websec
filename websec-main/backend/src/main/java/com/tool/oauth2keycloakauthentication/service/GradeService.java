package com.tool.oauth2keycloakauthentication.service;
import com.tool.oauth2keycloakauthentication.dto.GradeBulkRequest;
import com.tool.oauth2keycloakauthentication.dto.GradeResponse;
import com.tool.oauth2keycloakauthentication.entity.Grade;
import com.tool.oauth2keycloakauthentication.repository.GradeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service @RequiredArgsConstructor
public class GradeService {
    private final GradeRepository gradeRepository;

    @Transactional
    public void saveBulkGrades(GradeBulkRequest request) {
        List<Grade> entities = request.getGrades().stream().map(dto -> {
            Grade g = new Grade();
            g.setClassId(request.getClassId());
            g.setAssessmentType(request.getAssessmentType());
            g.setStudentId(dto.getStudentId());
            g.setScore(dto.getScore());
            g.setNotes(dto.getNotes());
            return g;
        }).collect(Collectors.toList());
        gradeRepository.saveAll(entities);
    }

    public List<GradeResponse> getGradesByStudentCode(String studentCode) {
        return gradeRepository.findByStudentId(studentCode).stream()
            .map(g -> new GradeResponse(g.getClassId(), g.getScore(), g.getAssessmentType(), g.getNotes()))
            .collect(Collectors.toList());
    }
}