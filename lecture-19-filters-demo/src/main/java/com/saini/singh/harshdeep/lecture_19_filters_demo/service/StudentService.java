package com.saini.singh.harshdeep.lecture_19_filters_demo.service;

import com.saini.singh.harshdeep.lecture_19_filters_demo.dto.StudentRequestDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void createStudent(StudentRequestDto request){
        System.out.println("Student Created");
        System.out.println("Name: "+ request.getName() + " Id: "+ request.getId() + " email " + request.getEmail());

        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}
