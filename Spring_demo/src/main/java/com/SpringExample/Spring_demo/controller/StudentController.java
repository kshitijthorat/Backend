package com.SpringExample.Spring_demo.controller;

import com.SpringExample.Spring_demo.dto.StudentDto;
import com.SpringExample.Spring_demo.entity.student;
import com.SpringExample.Spring_demo.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/student")
    public List<student> getStudent(){
        return studentRepository.findAll();
    }
}
