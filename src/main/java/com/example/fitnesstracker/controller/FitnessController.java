package com.example.fitnesstracker.controller;
import com.example.fitnesstracker.dto.User;
import com.example.fitnesstracker.dto.WorkoutPlan;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/api")
public class FitnessController {
    private List<User> users = new ArrayList<>();
    private List<WorkoutPlan> workouts = new ArrayList<>();

    @GetMapping("/status")
    public String status() {
        return "Fitness Tracker API is running";
    }
    @GetMapping("/users")
    public List<User> getUsers() {
        return users;
    }
    @GetMapping("/workouts")
    public List<WorkoutPlan> getWorkouts() {
        return workouts;
    }
    @PostMapping("/user")
    public User createUser(@RequestBody User user) {
        users.add(user);
        return user;
    }
    @PostMapping("/workout")
    public WorkoutPlan createWorkout(@RequestBody WorkoutPlan workoutPlan) {
        workouts.add(workoutPlan);
        return workoutPlan;
    }
}