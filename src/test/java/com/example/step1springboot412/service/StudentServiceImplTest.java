package com.example.step1springboot412.service;

import com.example.step1springboot412.model.Student;
import com.example.step1springboot412.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StudentServiceImplTest {

    @Autowired
    private StudentRepository repository;

    @Test
    void getAllStudents() {
        List<Student> items = repository.findAll();
        assertEquals(1, items.size());
    }

    @Test
    public void testFindOne() {
        Student student = repository.findById(1L).get();
        assertEquals("sarthak giri ", student.getStudName());
    }
}
