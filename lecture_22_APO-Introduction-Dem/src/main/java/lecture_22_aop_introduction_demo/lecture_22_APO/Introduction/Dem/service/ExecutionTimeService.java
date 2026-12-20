package lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service;

import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.dto.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ExecutionTimeService implements StudentService{

    private final LoggingDecorator loggingDecorator;

    public ExecutionTimeService(LoggingDecorator loggingDecorator){
        this.loggingDecorator=loggingDecorator;
    }

    @Override
    public void createStudent(Student student) {

        Long startTime= System.currentTimeMillis();

        loggingDecorator.createStudent(student);

        Long endTime= System.currentTimeMillis();

        System.out.println("Duration = " + (endTime-startTime));
    }
}
