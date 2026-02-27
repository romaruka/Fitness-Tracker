package com.example.fitnesstracker.dto;
public class WorkoutPlan {
    private int id;
    private String title;
    private int duration;
    private int calories;
    public WorkoutPlan() {}
    public WorkoutPlan(int id, String title, int duration, int calories) {
        this.id = id;
        this.title = title;
        this.duration = duration;
        this.calories = calories;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }
}