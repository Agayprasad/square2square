package com.stackroute;

import java.util.HashMap;
import java.util.Map;

import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotEmail;
import com.stackroute.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@SpringBootApplication
@RestController
public class EmailServiceApplication {

	@Autowired
	private EmailService service;

	@PostMapping("/sendingbookingemail")
	public MailResponse sendBookingEmail(Model model, @RequestBody BookingEmail bookingEmail) {
		model.addAttribute("email",bookingEmail);
		return service.sendBookingEmail( model, bookingEmail);
	}

	@PostMapping("/sendingslotemail")
	public MailResponse sendSlotEmail(Model model, @RequestBody SlotEmail slotEmail) {
		model.addAttribute("email",slotEmail);
		return service.sendSlotEmail( model, slotEmail);
	}

	public static void main(String[] args) {

		SpringApplication.run(EmailServiceApplication.class, args);
	}

	}

