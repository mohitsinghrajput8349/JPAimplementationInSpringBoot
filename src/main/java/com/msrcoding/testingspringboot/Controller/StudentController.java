package com.msrcoding.testingspringboot.Controller;

import com.msrcoding.testingspringboot.Model.Student;
import com.msrcoding.testingspringboot.Repository.StudentRepository;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // Add a new student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repo.save(student);
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    @GetMapping("/hello")
    public String hello() { return "Hi"; }
}
