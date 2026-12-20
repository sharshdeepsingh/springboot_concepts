package lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.controller;


import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.dto.Student;
import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service.ExecutionTimeService;
import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service.LoggingDecorator;
import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service.StudentService;
import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service.StudentServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {


    private final ExecutionTimeService executionTimeService;

    public StudentController( ExecutionTimeService executionTimeService,LoggingDecorator loggingDecorator) {
        this.executionTimeService = executionTimeService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        executionTimeService.createStudent(student);
        return ResponseEntity.ok("DONE:  Student Created Successfully");
    }

}
