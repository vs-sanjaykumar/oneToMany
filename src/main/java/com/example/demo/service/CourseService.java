package com.example.demo.service;

import com.example.demo.model.Course;
import com.example.demo.model.University;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UniversityRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepo;
    private final UniversityRepository uniRepo;

    public CourseService(CourseRepository courseRepo, UniversityRepository uniRepo) {
        this.courseRepo = courseRepo;
        this.uniRepo = uniRepo;
    }

    public Course createCourse(Course course) {

        if (course.getUniversity() != null && course.getUniversity().getId() == null) {
            University saved = uniRepo.save(course.getUniversity());
            course.setUniversity(saved);
            saved.getCourses().add(course);
        }
        else if (course.getUniversity() != null && course.getUniversity().getId() != null) {
            University existing = uniRepo.findById(course.getUniversity().getId()).orElseThrow();
            course.setUniversity(existing);
            existing.getCourses().add(course);
        }

        return courseRepo.save(course);
    }

    public Course updateCourse(Long id, Course c) {
        Course ex = courseRepo.findById(id).orElseThrow();
        ex.setTitle(c.getTitle());
        ex.setDuration(c.getDuration());
        ex.setFees(c.getFees());
        return courseRepo.save(ex);
    }

    public void deleteCourse(Long id) { courseRepo.deleteById(id); }

    public Course assignUniversityToCourse(Long courseId, Long uniId) {
        Course c = courseRepo.findById(courseId).orElseThrow();
        University u = uniRepo.findById(uniId).orElseThrow();
        c.setUniversity(u);
        u.getCourses().add(c);
        return courseRepo.save(c);
    }
}
