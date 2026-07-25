package com.example.step1springboot412.config;

import com.example.step1springboot412.model.Course;
import com.example.step1springboot412.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.format.FormatterRegistry;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Needed so the multi-select "courses" dropdown on update_student.html can bind
// the submitted String option values back into Course entities on save.
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final CourseRepository courseRepository;

    @Autowired
    public WebConfig(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void addFormatters(@NonNull FormatterRegistry registry) {
        registry.addConverter(new Converter<String, Course>() {
            @Override
            public Course convert(String id) {
                if (id == null || id.isEmpty()) {
                    return null;
                }
                return courseRepository.findById(Long.parseLong(id)).orElse(null);
            }
        });
    }
}
