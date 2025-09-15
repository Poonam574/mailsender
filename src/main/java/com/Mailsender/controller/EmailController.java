package com.Mailsender.controller;

import com.Mailsender.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/send")
public class EmailController {

    @Autowired
    private EmailService emailService;
    @PostMapping("/sending")
    public void share(){
        emailService.send("poonam", "poonam@pookalal", "1234555");
        return;
    }
}
