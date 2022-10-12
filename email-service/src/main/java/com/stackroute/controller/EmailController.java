package com.stackroute.controller;

import com.stackroute.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("api/v7")
public class EmailController {

    @Autowired
    EmailService emailService;

}
