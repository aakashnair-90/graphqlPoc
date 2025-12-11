package com.example.GraphQlPoc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.GraphQlPoc.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

