package com.example.dbsga.service.impl;

import com.example.dbsga.entity.Course;
import com.example.dbsga.repository.CourseRepository;
import com.example.dbsga.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> listAll() {
        return courseRepository.findAll();
    }
}
