package com.example.dbsga.repository;

import com.example.dbsga.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT DISTINCT s FROM Student s INNER JOIN FETCH s.courses")
    List<Student> findAllWithCourses();

    @Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c WHERE c.title = :title")
    List<Student> findByCourseTitle(@Param("title") String title);
}
