package com.stackroute;

import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.service.EmailService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.ui.Model;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import static org.junit.Assert.assertEquals;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.validation.constraints.Email;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertTrue;
import static org.mockito.Matchers.any;
import static org.mockito.Mockito.doNothing;


@ContextConfiguration(classes = {EmailService.class})
@ExtendWith(SpringExtension.class)



@SpringBootTest
class EmailServiceApplicationTests {

	@Autowired
	private EmailService emailService;

	@Autowired
	private Configuration config;

	@MockBean
	private JavaMailSender sender;
	@Test
	public void sendBookingEmail(Model model, BookingEmail request)
	{
		MailResponse response = new MailResponse();
		MimeMessage message = sender.createMimeMessage();
		try {
			// set mediaType
			MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
					StandardCharsets.UTF_8.name());

			Template t = config.getTemplate("booking-email-template.ftl");
			String html = FreeMarkerTemplateUtils.processTemplateIntoString(t, model);

			//helper.setTo(request.getTo());
			helper.setTo(new String[]{"divvelagowtham@gmail.com", "square2squarenotify@gmail.com"});
			helper.setText(html, true);
			helper.setSubject("Booking Details"); //request.getSubject()
			helper.setFrom("square2squarenotify@gmail.com"); //request.getFrom()

			sender.send(message);
			response.setMessage("mail send to : " + request.getCustomerEmailId() +" "+ request.getOwnerEmailId());
			response.setStatus(Boolean.TRUE);
		}
		catch (MessagingException | IOException | TemplateException e)
		{
			response.setMessage("Mail Sending failure : "+ "Required data is missing");
			response.setStatus(Boolean.FALSE);
		}
		assertEquals("mail send to : vijaykumarkunchala1999@gmail.com divvelagowtham@gmail.com",response.getMessage());
		assertTrue(response.isStatus());
	}

	@Test
	public void testsendBookingEmail(Model model, BookingEmail request)
	{
		MailResponse response = new MailResponse();
		MimeMessage message = sender.createMimeMessage();
		try {
			// set mediaType
			MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
					StandardCharsets.UTF_8.name());

			Template t = config.getTemplate("booking-email-template.ftl");
			String html = FreeMarkerTemplateUtils.processTemplateIntoString(t, model);

			//helper.setTo(request.getTo());
			helper.setTo(new String[]{"divvelagowthamgmail.com", "square2squarenotifygmail.com"});
			helper.setText(html, true);
			helper.setSubject("Booking Details"); //request.getSubject()
			helper.setFrom("square2squarenotify@gmail.com"); //request.getFrom()

			sender.send(message);
			response.setMessage("mail send to : " + request.getCustomerEmailId() +" "+ request.getOwnerEmailId());
			response.setStatus(Boolean.TRUE);
		}
		catch (MessagingException | IOException | TemplateException e)
		{
			response.setMessage("Mail Sending failure : "+ "Required data is missing");
			response.setStatus(Boolean.FALSE);
		}
		assertEquals("ownerEmailId:give the correct email customerEmailId: give the correct email",response.getMessage());
	}
}
