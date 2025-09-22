package com.workintech.jpa_intro.jpa_intro.repository;

import com.workintech.jpa_intro.jpa_intro.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {


    @Query("select s from Student s  where s.firstName ilike %:name% ")
    List<Student> searchByFirstName(String name);


}
