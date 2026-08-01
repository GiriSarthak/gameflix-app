package com.example.step1springboot412.service;

import com.example.step1springboot412.model.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class CourseServiceImplTest {

    @Autowired
    private CourseService courseService;

    // Test 1: baseline - service returns a non empty list of real courses
    @Test
    void getAllCourses_ShouldReturnNonEmptyList() {
        List<Course> courses = courseService.getAllCourses();
        assertNotNull(courses);
        assertFalse(courses.isEmpty());
    }

    // Test 2: baseline - a known course can be fetched by id and has the expected name
    @Test
    void getCourseById_ShouldReturnCorrectCourse() {
        List<Course> courses = courseService.getAllCourses();
        assertFalse(courses.isEmpty(), "Expected at least one course to already exist");

        Course expected = courses.get(0);
        Course actual = courseService.getCourseById(expected.getId());

        assertNotNull(actual);
        assertEquals(expected.getCourseName(), actual.getCourseName());
    }

    // Test 3 (additional): saving a new course actually persists it and increases the count
    @Test
    void saveCourse_ShouldPersistAndIncreaseCount() {
        int countBefore = courseService.getAllCourses().size();

        Course newCourse = new Course();
        newCourse.setCourseDept("TEST");
        newCourse.setCourseNum("999");
        newCourse.setCourseName("junit_test_course");
        newCourse.setCourseStuds("0");

        courseService.saveCourse(newCourse);

        List<Course> coursesAfter = courseService.getAllCourses();
        assertEquals(countBefore + 1, coursesAfter.size());

        Optional<Course> saved = coursesAfter.stream()
                .filter(c -> "junit_test_course".equals(c.getCourseName()))
                .findFirst();
        assertTrue(saved.isPresent(), "Newly saved course should be retrievable");

        // clean up so repeated test runs stay idempotent
        courseService.deleteCourseById(saved.get().getId());
    }

    // Test 4 (additional): deleting a course removes it, and fetching it afterward throws
    @Test
    void deleteCourseById_ShouldRemoveCourseAndThrowOnFutureLookup() {
        Course newCourse = new Course();
        newCourse.setCourseDept("TEST");
        newCourse.setCourseNum("998");
        newCourse.setCourseName("junit_delete_course");
        newCourse.setCourseStuds("0");

        courseService.saveCourse(newCourse);

        Course saved = courseService.getAllCourses().stream()
                .filter(c -> "junit_delete_course".equals(c.getCourseName()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Setup failed: course was not saved"));

        long savedId = saved.getId();
        courseService.deleteCourseById(savedId);

        assertThrows(RuntimeException.class, () -> courseService.getCourseById(savedId));
    }
}