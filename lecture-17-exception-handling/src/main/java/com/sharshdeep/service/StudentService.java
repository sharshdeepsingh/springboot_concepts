package com.sharshdeep.service;

import com.sharshdeep.dto.request.CreateStudentRequestDto;
import com.sharshdeep.dto.request.UpdateStudentRequestDto;
import com.sharshdeep.dto.response.CreateStudentResponseDto;
import com.sharshdeep.dto.response.UpdateStudentResponseDto;
import com.sharshdeep.entitiy.Student;
import com.sharshdeep.exception.DuplicateResourceException;
import com.sharshdeep.exception.ResourceNotFoundException;
import com.sharshdeep.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<CreateStudentResponseDto> getAllStudents() {

        List<Student> studentList = studentRepository.findByDeletedFalse();
        List<CreateStudentResponseDto> studentListDto = new ArrayList<>();
        for(Student s: studentList){
            studentListDto.add(mapToDto(s));
        }
        return studentListDto;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto) {

     Student student =mapToEntity(studentReqDto);


        // Not required as it is being done under mapToDto cmethod
//        student.setCreatedAt(LocalDateTime.now());
//        student.setUpdatedAt(LocalDateTime.now());

        if(emailExists(student)){
            throw new DuplicateResourceException("Student with email "+student.getEmail()
            + " already exists");
        }
     Student studentResponse=studentRepository.save(student);

     return mapToDto(studentResponse);
    }

    private boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }

    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto responseDto= new CreateStudentResponseDto();
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setEmail(student.getEmail());
        responseDto.setMessage("Student Record has been created");
        responseDto.setCreateAt(student.getCreatedAt());
        responseDto.setSubject(student.getSubject());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
        Student student=new Student();
        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());

        student.setDeleted(false);

        return student;

        // we will use builder design pattern
    }

    public CreateStudentResponseDto getStudentById(Long studentId) {
// Student studentResp=studentRepository.findById(studentId).orElse(null);

        Student studentResp=studentRepository
                .findById(studentId)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id: "+studentId +" not found"));

    ////
////        if(studentResponse.isEmpty()){
////            return null;
////        }
//        return mapToDto(studentResponse.get());

        return mapToDto(studentResp);

    }

    public UpdateStudentResponseDto updateStudentById(Long studentId, UpdateStudentRequestDto studentRequest) {

        Student existingStudent= studentRepository.findByIdAndDeletedFalse(studentId).orElseThrow(
                ()->new ResourceNotFoundException("Student with id: "+ studentId + " not found "));

//        if (existingStudent.isEmpty()) {
//            return null;
//        }


        existingStudent.setDeleted(false);
        existingStudent.setName(studentRequest.getName());
        existingStudent.setAge(studentRequest.getAge());
//        studentToSave.setEmail(studentRequest.getEmail());
        existingStudent.setSubject(studentRequest.getSubject());
        existingStudent.setRollNo(studentRequest.getRollNo());
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent =studentRepository.save(existingStudent);

        return mapToUpdateDto(savedStudent);
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student savedStudent) {
        UpdateStudentResponseDto responseDto= new UpdateStudentResponseDto();
        responseDto.setId(savedStudent.getId());
        responseDto.setName(savedStudent.getName());
        responseDto.setAge(savedStudent.getAge());
        responseDto.setRollNo(savedStudent.getRollNo());
        responseDto.setEmail(savedStudent.getEmail());
        responseDto.setMessage("Student Record has been created");
//        responseDto.setCreateAt(savedStudent.getCreatedAt());
        responseDto.setSubject(savedStudent.getSubject());
        responseDto.setUpdatedAt(savedStudent.getUpdatedAt());

        return responseDto;
    }

    public void deleteStudentById(Long id) {

      Student studentToBeDeleted= studentRepository.findById(id)
               .orElseThrow(()->
                       new ResourceNotFoundException("Student with id : "+ id + " not found"));

       studentRepository.delete(studentToBeDeleted);
    }


    public void softDeleteStudentById(Long id) {

        Student studentToBeDeleted = studentRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("Student with id "+ id + " does not exists")
                );
        studentToBeDeleted.setDeleted(true);

        studentRepository.save(studentToBeDeleted);

    }
}
