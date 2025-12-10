package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/course")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService s) { this.service = s; }

    @PostMapping
    public Course create(@RequestBody Course c) { return service.createCourse(c); }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course c) { return service.updateCourse(id, c); }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) { service.deleteCourse(id); return "Deleted"; }

    @PostMapping("/{courseId}/assign/{universityId}")
    public Course assign(@PathVariable Long courseId, @PathVariable Long universityId) {
        return service.assignUniversityToCourse(courseId, universityId);
    }
}
