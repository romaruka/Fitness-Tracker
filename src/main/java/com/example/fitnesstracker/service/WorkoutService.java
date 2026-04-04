package com.example.fitnesstracker.service;

import com.example.fitnesstracker.model.*;
import com.example.fitnesstracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WorkoutService {

    @Autowired private WorkoutRepository workoutRepository;
    @Autowired private UserRepository userRepository;

    public List<Workout> getUserWorkouts(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return workoutRepository.findByUser(user);
    }

    public void addWorkout(Workout workout, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        workout.setUser(user);
        if (workout.getDate() == null) workout.setDate(LocalDate.now());
        workoutRepository.save(workout);
    }

    public void deleteWorkout(Long id) {
        workoutRepository.deleteById(id);
    }

    public long getWeeklyCount(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        LocalDate monday = LocalDate.now().with(java.time.DayOfWeek.MONDAY);
        LocalDate sunday = LocalDate.now().with(java.time.DayOfWeek.SUNDAY);
        return workoutRepository.findByUserAndDateBetween(user, monday, sunday).size();
    }


    public long getMonthlyCount(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        LocalDate first = LocalDate.now().withDayOfMonth(1);
        LocalDate last = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        return workoutRepository.findByUserAndDateBetween(user, first, last).size();
    }

    public long getTotalCount(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return workoutRepository.countByUser(user);
    }
}
