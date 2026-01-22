package com.tool.oauth2keycloakauthentication.dto;
import lombok.Data;

@Data
public class StudentRegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String phone;
}