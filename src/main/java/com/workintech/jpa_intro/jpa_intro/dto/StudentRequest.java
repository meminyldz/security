package com.workintech.jpa_intro.jpa_intro.dto;

import com.workintech.jpa_intro.jpa_intro.entity.Student;

public class StudentRequest {
    private Student student;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}