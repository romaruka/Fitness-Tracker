package com.example.fitnesstracker.service;

import com.example.fitnesstracker.model.*;
import com.example.fitnesstracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoalService {

    @Autowired private GoalRepository goalRepository;
    @Autowired private UserRepository userRepository;

    public List<Goal> getUserGoals(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return goalRepository.findByUser(user);
    }

    public void addGoal(Goal goal, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        goal.setUser(user);
        goal.setCurrentWorkouts(0);
        goal.setCompleted(false);
        goalRepository.save(goal);
    }

    public void deleteGoal(Long id) {
        goalRepository.deleteById(id);
    }

    public void updateProgress(Long id, int workoutsDone) {
        Goal goal = goalRepository.findById(id).orElseThrow();
        goal.setCurrentWorkouts(workoutsDone);
        if (workoutsDone >= goal.getTargetWorkouts()) {
            goal.setCompleted(true);
        }
        goalRepository.save(goal);
    }
}
