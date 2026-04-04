package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;


    @PostMapping("/send")
    public String send(@RequestParam String to) {
        emailService.sendEmail(
            to,
            "Hello from Fitness Tracker",
            "This is a test message from Fitness Tracker!"
        );
        return "Email sent to " + to;
    }
}
