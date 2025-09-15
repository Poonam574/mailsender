package com.Mailsender.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    public void send(String name, String email,String password){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(name);
        message.setText(email);
        message.setSubject(password);
        javaMailSender.send(message);
    }

}
