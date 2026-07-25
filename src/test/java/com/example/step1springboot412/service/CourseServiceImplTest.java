package com.example.step1springboot412.service;

import com.example.step1springboot412.model.Course;
import com.example.step1springboot412.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CourseServiceImplTest {

    @Autowired
    private CourseRepository repository;

    @Test
    void getAllCourses() {
        List<Course> items = repository.findAll();
        assertEquals(1, items.size());
    }

    @Test
    public void testFindOne() {
        Course course = repository.findById(3L).get();
        assertEquals("sci123", course.getCourseName());
    }
}
