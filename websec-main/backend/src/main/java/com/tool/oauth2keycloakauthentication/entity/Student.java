package com.tool.oauth2keycloakauthentication.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity @Table(name = "students") @Data
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true) private String username;
    @Column(unique = true) private String email;
    private String fullName;
    private String phone;
    private String studentCode;
}