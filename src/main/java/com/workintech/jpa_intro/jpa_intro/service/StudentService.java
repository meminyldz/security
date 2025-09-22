package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.Student;

import java.util.List;

public interface StudentService {

    Student save (Student student);
    List<Student> findAll ();

    Student findById(Long id);

    List<Student> searchByFiirstName(String name);
}
