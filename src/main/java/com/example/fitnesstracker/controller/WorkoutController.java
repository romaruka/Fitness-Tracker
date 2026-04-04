package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.model.Workout;
import com.example.fitnesstracker.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    @GetMapping
    public String list(Model model, Authentication auth) {
        String username = auth.getName();
        model.addAttribute("workouts", workoutService.getUserWorkouts(username));
        model.addAttribute("workout", new Workout());
        model.addAttribute("weekly", workoutService.getWeeklyCount(username));
        model.addAttribute("monthly", workoutService.getMonthlyCount(username));
        model.addAttribute("total", workoutService.getTotalCount(username));
        return "workout/list";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Workout workout, Authentication auth) {
        workoutService.addWorkout(workout, auth.getName());
        return "redirect:/workouts";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        workoutService.deleteWorkout(id);
        return "redirect:/workouts";
    }
}
