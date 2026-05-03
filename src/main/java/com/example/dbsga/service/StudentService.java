package com.example.dbsga.service;

import com.example.dbsga.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> listAll();

    List<Student> listAllWithCourses();

    Student getById(Long id);

    Student create(Student student);

    Student update(Long id, Student updated);
}
