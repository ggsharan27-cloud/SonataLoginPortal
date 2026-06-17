package com.sonata.sonataloginportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendHostMail(String email, String phone, String password) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo("ggsharan27@gmail.com");
        message.setSubject("New Login Received");
        message.setText(
                "A user has logged in.\n\n" +
                        "Email : " + email + "\n" +
                        "Phone : " + phone + "\n" +
                        "Password : " + password
        );
        mailSender.send(message);
    }
     public void sendUserMail(String userEmail) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(userEmail);
        message.setSubject("Login Successful");

        message.setText(
                "Hello,\n\n" +
                        "You have successfully logged into the Sonata Software Portal.\n\n" +
                        "Thank You."
        );

        mailSender.send(message);
    }
}