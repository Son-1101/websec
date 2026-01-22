package com.tool.oauth2keycloakauthentication.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class GradeResponse {
    private String subject;
    private Double score;
    private String type;
    private String notes;
}