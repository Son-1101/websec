package com.tool.oauth2keycloakauthentication.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Table(name = "grades") @Data
public class Grade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String classId;
    private String assessmentType;
    private String studentId;
    private Double score;
    private String notes;
}