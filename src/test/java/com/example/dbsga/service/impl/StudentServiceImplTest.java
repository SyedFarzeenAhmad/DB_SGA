package com.example.dbsga.service.impl;

import com.example.dbsga.entity.Course;
import com.example.dbsga.entity.Student;
import com.example.dbsga.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Test
    void listAllReturnsRepositoryResults() {
        List<Student> students = List.of(new Student("Ava", "ava@example.com"));
        when(studentRepository.findAll()).thenReturn(students);

        List<Student> result = studentService.listAll();

        assertThat(result).isSameAs(students);
        verify(studentRepository).findAll();
    }

    @Test
    void listAllWithCoursesReturnsRepositoryResults() {
        List<Student> students = List.of(new Student("Mia", "mia@example.com"));
        when(studentRepository.findAllWithCourses()).thenReturn(students);

        List<Student> result = studentService.listAllWithCourses();

        assertThat(result).isSameAs(students);
        verify(studentRepository).findAllWithCourses();
    }

    @Test
    void getByIdReturnsStudentWhenFound() {
        Student student = new Student("Leo", "leo@example.com");
        when(studentRepository.findById(10L)).thenReturn(Optional.of(student));

        Student result = studentService.getById(10L);

        assertThat(result).isSameAs(student);
    }

    @Test
    void getByIdThrowsWhenMissing() {
        when(studentRepository.findById(44L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.getById(44L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("Student not found");
    }

    @Test
    void createSetsStudentOnCourses() {
        Student student = new Student("Noah", "noah@example.com");
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Math", 4));
        courses.add(new Course("Biology", 3));
        student.setCourses(courses);

        when(studentRepository.save(student)).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.create(student);

        assertThat(result).isSameAs(student);
        assertThat(result.getCourses()).hasSize(2);
        assertThat(result.getCourses())
                .allSatisfy(course -> assertThat(course.getStudent()).isSameAs(student));
        verify(studentRepository).save(student);
    }

    @Test
    void updateReplacesCoursesWhenProvided() {
        Student existing = new Student("Zoe", "zoe@example.com");
        existing.addCourse(new Course("History", 3));

        Student updated = new Student("Zoe Hart", "zoe.hart@example.com");
        updated.setCourses(List.of(new Course("Physics", 4), new Course("Chemistry", 3)));

        when(studentRepository.findById(2L)).thenReturn(Optional.of(existing));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.update(2L, updated);

        assertThat(result.getName()).isEqualTo("Zoe Hart");
        assertThat(result.getEmail()).isEqualTo("zoe.hart@example.com");
        assertThat(result.getCourses()).hasSize(2);
        assertThat(result.getCourses())
                .allSatisfy(course -> assertThat(course.getStudent()).isSameAs(existing));
    }

    @Test
    void updateKeepsCoursesWhenEmpty() {
        Student existing = new Student("Sam", "sam@example.com");
        existing.addCourse(new Course("Economics", 3));

        Student updated = new Student("Sam Lee", "sam.lee@example.com");
        updated.setCourses(Collections.emptyList());

        when(studentRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.update(5L, updated);

        assertThat(result.getName()).isEqualTo("Sam Lee");
        assertThat(result.getEmail()).isEqualTo("sam.lee@example.com");
        assertThat(result.getCourses()).hasSize(1);
    }
}
