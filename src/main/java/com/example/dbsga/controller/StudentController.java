package com.example.dbsga.controller;

import com.example.dbsga.entity.Course;
import com.example.dbsga.entity.Student;
import com.example.dbsga.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.listAllWithCourses());
        return "student-list";
    }

    @GetMapping("/new")
    public String showCreateForm() {
        return "student-add";
    }

    @PostMapping
    public String createStudent(@RequestParam String name,
                                @RequestParam String email,
                                @RequestParam(required = false) String courseTitles,
                                @RequestParam(required = false) String courseCredits) {
        Student student = new Student(name, email);
        addCoursesFromInput(student, courseTitles, courseCredits);
        studentService.create(student);
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getById(id);
        model.addAttribute("student", student);
        model.addAttribute("courseTitles", joinCourseTitles(student));
        model.addAttribute("courseCredits", joinCourseCredits(student));
        return "student-edit";
    }

    @PostMapping("/{id}")
    public String updateStudent(@PathVariable Long id,
                                @RequestParam String name,
                                @RequestParam String email,
                                @RequestParam(required = false) String courseTitles,
                                @RequestParam(required = false) String courseCredits) {
        Student updated = new Student(name, email);
        addCoursesFromInput(updated, courseTitles, courseCredits);
        studentService.update(id, updated);
        return "redirect:/students";
    }

    @GetMapping("/{id}")
    public String viewStudent(@PathVariable Long id, Model model) {
        Student student = studentService.getById(id);
        model.addAttribute("students", List.of(student));
        return "student-list";
    }

    private void addCoursesFromInput(Student student, String courseTitles, String courseCredits) {
        List<String> titles = splitCsv(courseTitles);
        List<String> credits = splitCsv(courseCredits);

        if (titles.isEmpty()) {
            return;
        }

        for (int i = 0; i < titles.size(); i++) {
            String title = titles.get(i);
            String creditValue = credits.size() > i ? credits.get(i) : "3";
            Integer creditInt = Integer.parseInt(creditValue.trim());
            student.addCourse(new Course(title, creditInt));
        }
    }

    private List<String> splitCsv(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return List.of(raw.split(","))
                .stream()
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
    }

    private String joinCourseTitles(Student student) {
        return student.getCourses().stream()
                .map(Course::getTitle)
                .collect(Collectors.joining(", "));
    }

    private String joinCourseCredits(Student student) {
        return student.getCourses().stream()
                .map(course -> String.valueOf(course.getCredits()))
                .collect(Collectors.joining(", "));
    }
}
