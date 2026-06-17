package com.sonata.sonataloginportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String password) {

        System.out.println("================================");
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phone);
        System.out.println("Password received");
        System.out.println("================================");

        emailService.sendHostMail(email, phone, password);

        emailService.sendUserMail(email);

        try {
            emailService.sendHostMail(email, phone, password);
            emailService.sendUserMail(email);
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return "dashboard";
    }
}