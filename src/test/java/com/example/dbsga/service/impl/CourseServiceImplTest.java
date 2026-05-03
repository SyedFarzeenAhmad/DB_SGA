package com.example.dbsga.service.impl;

import com.example.dbsga.entity.Course;
import com.example.dbsga.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Test
    void listAllReturnsRepositoryResults() {
        List<Course> courses = List.of(new Course("Math", 4));
        when(courseRepository.findAll()).thenReturn(courses);

        List<Course> result = courseService.listAll();

        assertThat(result).isSameAs(courses);
        verify(courseRepository).findAll();
    }
}
