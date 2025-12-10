package com.example.demo.service;

import com.example.demo.model.Course;
import com.example.demo.model.University;
import com.example.demo.repository.UniversityRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UniversityService {

    private final UniversityRepository repo;

    public UniversityService(UniversityRepository repo) {
        this.repo = repo;
    }

    public University createUniversity(University university) {
        for (Course c : university.getCourses()) {
            c.setUniversity(university);
        }
        return repo.save(university);
    }

    public University updateUniversity(Long id, University u) {
        University ex = repo.findById(id).orElseThrow();
        ex.setName(u.getName());
        ex.setCity(u.getCity());
        ex.setType(u.getType());
        ex.getCourses().clear();
        for (Course c : u.getCourses()) ex.addCourse(c);
        return repo.save(ex);
    }

    public void deleteUniversity(Long id) { repo.deleteById(id); }

    public University assignCourse(Long id, Course c) {
        University uni = repo.findById(id).orElseThrow();
        uni.addCourse(c);
        return repo.save(uni);
    }

    public List<University> getAll() { return repo.findAll(); }
    public University getById(Long id) { return repo.findById(id).orElseThrow(); }
}
