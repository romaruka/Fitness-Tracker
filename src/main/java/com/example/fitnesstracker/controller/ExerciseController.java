package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.repository.ExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/exercises")
public class ExerciseController {

    @Autowired
    private ExerciseRepository exerciseRepository;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            model.addAttribute("exercises", exerciseRepository.findByCategory(category));
            model.addAttribute("selectedCategory", category);
        } else {
            model.addAttribute("exercises", exerciseRepository.findAll());
            model.addAttribute("selectedCategory", "");
        }
        return "exercise/list";
    }
}
