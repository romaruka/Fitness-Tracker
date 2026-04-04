package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.service.EmailService;
import com.example.fitnesstracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute User user,
                           BindingResult bindingResult,
                           Model model) {


        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            userService.register(user);


            try {
                emailService.sendWelcomeEmail(user.getUsername(), user.getUsername());
            } catch (Exception e) {
                System.out.println("Email not sent: " + e.getMessage());
            }

            return "redirect:/login";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
