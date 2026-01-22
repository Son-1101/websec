package com.tool.oauth2keycloakauthentication.dto;
import lombok.Data;
import java.util.List;

@Data
public class GradeBulkRequest {
    private String classId;
    private String assessmentType;
    private List<StudentGradeDTO> grades;

    @Data public static class StudentGradeDTO {
        private String studentId;
        private Double score;
        private String notes;
    }
}