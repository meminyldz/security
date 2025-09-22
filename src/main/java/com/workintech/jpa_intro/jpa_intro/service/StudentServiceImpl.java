package com.workintech.jpa_intro.jpa_intro.service;

import com.workintech.jpa_intro.jpa_intro.entity.Student;
import com.workintech.jpa_intro.jpa_intro.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student save(Student student) {
        return studentRepository.saveAndFlush(student);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        Optional<Student> studentOptional = studentRepository.findById(5L);
        if(studentOptional.isPresent()){
            return studentOptional.get();
        }
        //throw Exception
        return null;
    }

    @Override
    public List<Student> searchByFiirstName(String name) {
        return studentRepository.searchByFirstName(name);
    }
}
