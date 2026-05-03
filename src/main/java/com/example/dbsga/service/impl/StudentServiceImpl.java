package com.example.dbsga.service.impl;

import com.example.dbsga.entity.Course;
import com.example.dbsga.entity.Student;
import com.example.dbsga.repository.StudentRepository;
import com.example.dbsga.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> listAll() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> listAllWithCourses() {
        return studentRepository.findAllWithCourses();
    }

    @Override
    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
    }

    @Override
    @Transactional
    public Student create(Student student) {
        for (Course course : student.getCourses()) {
            course.setStudent(student);
        }
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public Student update(Long id, Student updated) {
        Student existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());

        if (updated.getCourses() != null && !updated.getCourses().isEmpty()) {
            existing.clearCourses();
            for (Course course : updated.getCourses()) {
                existing.addCourse(course);
            }
        }

        return studentRepository.save(existing);
    }
}
