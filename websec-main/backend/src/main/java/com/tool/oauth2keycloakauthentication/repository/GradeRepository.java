package com.tool.oauth2keycloakauthentication.repository;
import com.tool.oauth2keycloakauthentication.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudentId(String studentId);
}