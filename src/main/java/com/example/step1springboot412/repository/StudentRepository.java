package com.example.step1springboot412.repository;

import com.example.step1springboot412.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
//    Optional<Student> findByStudentId(Long sid);
}
