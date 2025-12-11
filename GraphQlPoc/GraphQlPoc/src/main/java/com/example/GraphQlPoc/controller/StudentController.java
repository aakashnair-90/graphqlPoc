package com.example.GraphQlPoc.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.GraphQlPoc.model.Student;
import com.example.GraphQlPoc.model.StudentInput;
import com.example.GraphQlPoc.service.StudentService;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    // -------------------- Query --------------------

    @QueryMapping
    public List<Student> getStudents() {
        return service.getAll();
    }

    @QueryMapping
    public Student getStudentById(@Argument Long id) {
        return service.getById(id);
    }

    // -------------------- Mutations --------------------

    @MutationMapping
    public Student createStudent(@Argument StudentInput input) {
        Student student = new Student();
        student.setName(input.getName());
        student.setEmail(input.getEmail());

        return service.createStudent(student);
    }

    @MutationMapping
    public Student updateStudent(@Argument Long id, 
                                 @Argument String name, 
                                 @Argument String email) {
        return service.updateStudent(id, name, email);
    }

    @MutationMapping
    public String deleteStudent(@Argument Long id) {
        return service.deleteStudent(id);
    }
}

