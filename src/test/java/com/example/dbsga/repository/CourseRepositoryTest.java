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
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void saveAndFindAllReturnsCourses() {
        Student student = new Student("Ella", "ella@example.com");
        studentRepository.save(student);

        Course course = new Course("Literature", 3);
        course.setStudent(student);

        courseRepository.save(course);

        List<Course> result = courseRepository.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Literature");
    }
}
