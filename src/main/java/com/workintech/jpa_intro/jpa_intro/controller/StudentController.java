package com.workintech.jpa_intro.jpa_intro.controller;

import com.workintech.jpa_intro.jpa_intro.dto.StudentRequest;
import com.workintech.jpa_intro.jpa_intro.dto.StudentResponse;
import com.workintech.jpa_intro.jpa_intro.entity.Student;
import com.workintech.jpa_intro.jpa_intro.repository.StudentRepository;
import com.workintech.jpa_intro.jpa_intro.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentRepository studentRepository;
    private StudentService studentService;

    @Autowired
    public StudentController(StudentRepository studentRepository, StudentService studentService) {
        this.studentRepository = studentRepository;
        this.studentService = studentService;
    }

    // Tüm öğrencileri getir
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Id'ye göre öğrenci getir
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // Yeni öğrenci ekle
    @PostMapping
    public StudentResponse createStudent(@RequestBody StudentRequest request) {
        StudentResponse response = new StudentResponse();
        response.setStudent(studentService.save(request.getStudent()));
        return response;
    }

    // Öğrenci güncelle
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setFirstName(updatedStudent.getFirstName());
        student.setCourses(updatedStudent.getCourses());

        return studentRepository.save(student);
    }

    // Öğrenci sil
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        studentRepository.delete(student);
    }
}
