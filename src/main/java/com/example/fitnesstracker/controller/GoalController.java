package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.model.Goal;
import com.example.fitnesstracker.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/goals")
public class GoalController {

    @Autowired
    private GoalService goalService;

    @GetMapping
    public String list(Model model, Authentication auth) {
        model.addAttribute("goals", goalService.getUserGoals(auth.getName()));
        model.addAttribute("goal", new Goal());
        return "goal/list";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Goal goal, Authentication auth) {
        goalService.addGoal(goal, auth.getName());
        return "redirect:/goals";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return "redirect:/goals";
    }

    @PostMapping("/progress/{id}")
    public String updateProgress(@PathVariable Long id,
                                  @RequestParam int workoutsDone) {
        goalService.updateProgress(id, workoutsDone);
        return "redirect:/goals";
    }
}
