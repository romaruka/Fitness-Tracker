package com.example.fitnesstracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    public void sendWelcomeEmail(String to, String username) {
        String subject = "Welcome to Fitness Tracker!";
        String text = "Hello, " + username + "!\n\n"
                + "You have successfully registered in Fitness Tracker.\n"
                + "Start tracking your workouts today!\n\n"
                + "Best regards,\nFitness Tracker Team";
        sendEmail(to, subject, text);
    }
}
