package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int duration;
    private double fees;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    @JsonBackReference
    private University university;

    public Course() {}

    public Course(String title, int duration, double fees) {
        this.title = title;
        this.duration = duration;
        this.fees = fees;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public double getFees() { return fees; }
    public void setFees(double fees) { this.fees = fees; }
    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }
}
