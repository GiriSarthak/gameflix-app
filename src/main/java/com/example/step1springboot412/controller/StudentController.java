package com.example.step1springboot412.controller;

import com.example.step1springboot412.model.Course;
import com.example.step1springboot412.model.Student;
import com.example.step1springboot412.service.CourseService;
import com.example.step1springboot412.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;
    @Autowired
    private CourseService courseService;

    @GetMapping("/studentList")
    public String viewStudentPage(Model model) {
        model.addAttribute("listStudents", studentService.getAllStudents());
        return "student_list";
    }

    @GetMapping("/showNewStudentForm")
    public String showNewStudentForm(Model model) {
        // create model attribute to bind form data
        Student student = new Student();
        model.addAttribute("student", student);
        return "new_student";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        log.info("saveStudent() : " + student.getSid());
        return "redirect:/studentList";
    }

    @GetMapping("/showStudFormForUpdate/{sid}")
    public String showStudFormForUpdate(@PathVariable(value = "sid") long sid, Model model) {
        // get student from the service
        Student student = studentService.getStudentById(sid);
        List<Course> allCourses = courseService.getAllCourses();
        model.addAttribute("allCourses", allCourses);
        // set student as a model attribute to pre-populate the form
        model.addAttribute("student", student);
        return "update_student";
    }

    @GetMapping("/deleteStudent/{sid}")
    public String deleteStudent(@PathVariable(value = "sid") long sid) {
        studentService.deleteStudentById(sid);
        return "redirect:/studentList";
    }

    // Handles both showing the "add course to student" page and processing
    // the selection, since the provided template submits via a plain GET form.
    @GetMapping("/student/addCourseStudent/{sid}/course")
    public String addCourseToStudent(@PathVariable("sid") long sid,
                                      @RequestParam(value = "courseId", required = false) Long courseId,
                                      Model model) {
        if (courseId != null) {
            Student student = studentService.getStudentById(sid);
            Course course = courseService.getCourseById(courseId);
            student.courses.add(course);
            studentService.saveStudent(student);
        }

        Student student = studentService.getStudentById(sid);
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("title", "Manage Courses for " + student.getStudName());
        return "student_course";
    }
}
