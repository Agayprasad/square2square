package com.stackroute.controller;

import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotEmail;
import com.stackroute.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v7")
public class EmailController {


    @Autowired
    private EmailService service;

    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application Email Service ";
    }

    @PostMapping("/sendingbookingemail")
    public MailResponse sendBookingEmail(Model model,@Valid @RequestBody BookingEmail bookingEmail) {
        model.addAttribute("email",bookingEmail);
        return service.sendBookingEmail( model, bookingEmail);
    }

    @PostMapping("/sendingslotemail")
    public MailResponse sendSlotEmail(@Valid @RequestBody SlotEmail slotEmail) {

        return service.sendSlotEmail(slotEmail);
    }
}
