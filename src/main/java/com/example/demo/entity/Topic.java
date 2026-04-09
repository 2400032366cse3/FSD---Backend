package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "topics")
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String instructor;
    private String level;
    private String learningUrl;

    public Topic() {}

    public Topic(String title, String description, String instructor, String level) {
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.level = level;
    }

    public Topic(String title, String description, String instructor, String level, String learningUrl) {
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.level = level;
        this.learningUrl = learningUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getLearningUrl() { return learningUrl; }
    public void setLearningUrl(String learningUrl) { this.learningUrl = learningUrl; }
}

