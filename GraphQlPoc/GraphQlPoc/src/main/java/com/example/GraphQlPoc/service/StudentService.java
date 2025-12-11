package com.example.GraphQlPoc.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GraphQlPoc.model.Student;
import com.example.GraphQlPoc.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Student createStudent(Student student) {
        return repository.save(student);
    }

    public Student updateStudent(Long id, String name, String email) {
        Student student = repository.findById(id).orElse(null);
        if (student == null) return null;

        if (name != null) student.setName(name);
        if (email != null) student.setEmail(email);

        return repository.save(student);
    }

    public String deleteStudent(Long id) {
        repository.deleteById(id);
        return "Student deleted with ID " + id;
    }
}

