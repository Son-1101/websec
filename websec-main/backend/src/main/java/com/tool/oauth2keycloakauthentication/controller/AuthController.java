package com.tool.oauth2keycloakauthentication.controller;
import com.tool.oauth2keycloakauthentication.dto.StudentRegistrationRequest;
import com.tool.oauth2keycloakauthentication.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/auth") @RequiredArgsConstructor
public class AuthController {
    private final StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody StudentRegistrationRequest request) {
        try {
            studentService.registerStudent(request);
            return ResponseEntity.ok("Đăng ký thành công!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}