package lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.service;

import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.dto.Student;
import lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {



    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public void createStudent(Student student)
    {

        System.out.println("Student Created Successfully");
        studentRepository.save();

    }
}
