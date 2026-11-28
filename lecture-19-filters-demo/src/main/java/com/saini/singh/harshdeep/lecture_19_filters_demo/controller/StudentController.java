package com.saini.singh.harshdeep.lecture_19_filters_demo.controller;

import com.saini.singh.harshdeep.lecture_19_filters_demo.dto.StudentRequestDto;
import com.saini.singh.harshdeep.lecture_19_filters_demo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody StudentRequestDto request){
        studentService.createStudent(request);
        return ResponseEntity.ok("DONE");
    }
}
