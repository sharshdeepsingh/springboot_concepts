package com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.controller;

import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.dto.StudentRequestDto;
import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.dto.StudentResponseDto;
import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.service.StudentService;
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
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentRequestDto request){
        StudentResponseDto responseDto=
                studentService.createStudent(request);
        return ResponseEntity.ok(responseDto);
    }
}
