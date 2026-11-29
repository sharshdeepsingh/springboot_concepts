package com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.service;

import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.dto.StudentRequestDto;
import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDto createStudent(StudentRequestDto request){
//        System.out.println("Student Created");
//        System.out.println("Name: "+ request.getName() + " Id: "+ request.getId() + " email " + request.getEmail());
        StudentResponseDto response= new StudentResponseDto();
        response.setName(request.getName());
        response.setMessage("DONE");

        return response;

    }
}
