package com.tool.oauth2keycloakauthentication.service;
import com.tool.oauth2keycloakauthentication.dto.StudentRegistrationRequest;
import com.tool.oauth2keycloakauthentication.entity.Student;
import com.tool.oauth2keycloakauthentication.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public void registerStudent(StudentRegistrationRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã tồn tại!");
        }
        Student student = new Student();
        student.setEmail(request.getEmail());
        student.setUsername(request.getUsername());
        student.setFullName(request.getFirstName() + " " + request.getLastName());
        student.setPhone(request.getPhone());
        student.setStudentCode(request.getUsername().toUpperCase()); 
        studentRepository.save(student);
    }
}