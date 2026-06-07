package com.ambeed.springbootapp.controller;

import com.ambeed.springbootapp.model.Student;
import com.ambeed.springbootapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class MainController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/index")
    public String index() {
        return "Spring Boot Server is running successfully!";
    }

    @GetMapping("/getall")
    public List<Student> getAllStudents() {-
        return studentRepository.findAll();
    }

    @GetMapping("/show/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentRepository.findById(id).orElse(null);
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setMajor(student.getMajor());
            existingStudent.setGrade(student.getGrade());
            return studentRepository.save(existingStudent);
        }
        return null;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentRepository.deleteById(id);
        return "Student with ID: " + id + " has been deleted.";
    }
}