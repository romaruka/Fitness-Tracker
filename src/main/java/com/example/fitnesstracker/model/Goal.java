package com.example.fitnesstracker.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "goals")
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private int targetWorkouts;
    private int currentWorkouts;
    private LocalDate deadline;
    private boolean completed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Goal() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getTargetWorkouts() { return targetWorkouts; }
    public void setTargetWorkouts(int targetWorkouts) { this.targetWorkouts = targetWorkouts; }

    public int getCurrentWorkouts() { return currentWorkouts; }
    public void setCurrentWorkouts(int currentWorkouts) { this.currentWorkouts = currentWorkouts; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public int getProgressPercent() {
        if (targetWorkouts == 0) return 0;
        int pct = (currentWorkouts * 100) / targetWorkouts;
        return Math.min(pct, 100);
    }
}
