package com.example.student_service.controller;

import com.example.student_service.entity.Student;
import com.example.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return repository.save(student);
    }

    @GetMapping("/{id}")
    public Map<String, Object> getStudentWithCourse(@PathVariable Long id) {

        Student student = repository.findById(id).orElse(null);

        if (student == null) {
            return Map.of("message", "Student not found");
        }

        Object course = restTemplate.getForObject(
                "http://localhost:8082/courses/" + student.getCourseId(),
                Object.class
        );

        Map<String, Object> response = new HashMap<>();
        response.put("student", student);
        response.put("course", course);

        return response;
    }
}