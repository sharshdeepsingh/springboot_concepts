package lecture_22_aop_introduction_demo.lecture_22_APO.Introduction.Dem.repository;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public void save(){
        System.out.println("Student Save");
    };
}
