package com.tool.oauth2keycloakauthentication.controller;
import com.tool.oauth2keycloakauthentication.dto.GradeBulkRequest;
import com.tool.oauth2keycloakauthentication.dto.GradeResponse;
import com.tool.oauth2keycloakauthentication.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/v1/grades") @RequiredArgsConstructor
public class GradeController {
    private final GradeService gradeService;

    @PostMapping("/bulk")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<String> saveBulkGrades(@RequestBody GradeBulkRequest request) {
        gradeService.saveBulkGrades(request);
        return ResponseEntity.ok("Đã lưu điểm!");
    }

    @GetMapping("/my-grades")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<GradeResponse>> getMyGrades(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(gradeService.getGradesByStudentCode(username.toUpperCase()));
    }
}