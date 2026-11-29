package com.sharshdeep.dto.request;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {

  @NotBlank(message = "Name Cannot be empty blank or null")
@Size(min = 2, max = 50, message = "Student should be between 2 and 50 character")
private String name;

@NotNull(message = "Age is required")
@Min(value = 18, message = "Student age should be 18 or more")
private Integer age;

@NotNull(message = "roll no is emty")
private Integer rollNo;

@NotBlank(message = "Email is required")
@Email(message = "Email is inavlid")
private String email;

@NotBlank(message = "Subject is required")
private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
public Integer getAge() { return age; }

public void setAge(Integer age) { this.age = age; }
public Integer getRollNo() { return rollNo; }
public void setRollNo(Integer rollNo) { this.rollNo = rollNo; }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
