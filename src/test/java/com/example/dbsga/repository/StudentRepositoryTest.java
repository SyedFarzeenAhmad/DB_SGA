package com.example.dbsga.repository;

import com.example.dbsga.entity.Course;
import com.example.dbsga.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = {
        "spring.sql.init.mode=never",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void findAllWithCoursesReturnsStudentsWithCourses() {
        Student first = studentWithCourses("Ava", "ava@example.com", List.of(
                new Course("Math", 4),
                new Course("Physics", 3)
        ));
        Student second = studentWithCourses("Liam", "liam@example.com", List.of(
                new Course("History", 3)
        ));

        studentRepository.saveAll(List.of(first, second));
        studentRepository.flush();

        List<Student> result = studentRepository.findAllWithCourses();

        assertThat(result).hasSize(2);
        assertThat(result)
                .allSatisfy(student -> assertThat(student.getCourses()).isNotEmpty());
    }

    @Test
    void findByCourseTitleReturnsMatchingStudents() {
        Student first = studentWithCourses("Mia", "mia@example.com", List.of(
                new Course("Algorithms", 4)
        ));
        Student second = studentWithCourses("Noah", "noah@example.com", List.of(
                new Course("Algorithms", 3),
                new Course("Biology", 3)
        ));
        Student third = studentWithCourses("Zoe", "zoe@example.com", List.of(
                new Course("History", 3)
        ));

        studentRepository.saveAll(List.of(first, second, third));
        studentRepository.flush();

        List<Student> result = studentRepository.findByCourseTitle("Algorithms");

        assertThat(result).hasSize(2);
        assertThat(result)
                .allSatisfy(student -> assertThat(student.getCourses())
                        .anySatisfy(course -> assertThat(course.getTitle()).isEqualTo("Algorithms"))
                );
    }

    private Student studentWithCourses(String name, String email, List<Course> courses) {
        Student student = new Student(name, email);
        courses.forEach(student::addCourse);
        return student;
    }
}
