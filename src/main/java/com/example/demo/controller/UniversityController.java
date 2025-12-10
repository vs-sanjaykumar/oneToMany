package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.model.University;
import com.example.demo.service.UniversityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/university")
public class UniversityController {

    private final UniversityService service;

    public UniversityController(UniversityService s) { this.service = s; }

    @PostMapping
    public University create(@RequestBody University u) { return service.createUniversity(u); }

    @PutMapping("/{id}")
    public University update(@PathVariable Long id, @RequestBody University u) { return service.updateUniversity(id, u); }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) { service.deleteUniversity(id); return "Deleted"; }

    @PostMapping("/{id}/add-course")
    public University addCourse(@PathVariable Long id, @RequestBody Course c) {
        return service.assignCourse(id, c);
    }

    @GetMapping
    public List<University> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public University getOne(@PathVariable Long id) { return service.getById(id); }
}
