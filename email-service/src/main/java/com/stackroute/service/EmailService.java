package com.stackroute.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotDetails;
import com.stackroute.dto.SlotEmail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender sender;

    @Autowired
    private Configuration config;

    public MailResponse sendBookingEmail(BookingEmail bookingEmail)
    {
        MailResponse response = new MailResponse();
        MimeMessage message = sender.createMimeMessage();
        try {
            // set mediaType
            MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name());

            Template t = config.getTemplate("booking-email-template.ftl");
            Map<String, Object> map = new HashMap<>();
            map.put("email", bookingEmail);
            String html = FreeMarkerTemplateUtils.processTemplateIntoString(t, map);

            //helper.setTo(bookingEmail.getTo());
            helper.setTo(new String[]{bookingEmail.getCustomerEmailId(), bookingEmail.getOwnerEmailId()});
            helper.setText(html, true);
            helper.setSubject("Booking Details"); //bookingEmail.getSubject()
            helper.setFrom("square2squarenotify@gmail.com"); //bookingEmail.getFrom()

            sender.send(message);
            response.setMessage("mail send to : " + bookingEmail.getCustomerEmailId() +" "+ bookingEmail.getOwnerEmailId());
            response.setStatus(Boolean.TRUE);


        }
        catch (MessagingException | IOException | TemplateException e)
        {
            response.setMessage("Mail Sending failure : "+ "Required data is missing");
            response.setStatus(Boolean.FALSE);
        }

        return response;
    }

    public MailResponse sendSlotEmail(SlotEmail slotEmail)
    {
        MailResponse response = new MailResponse();
        MimeMessage message = sender.createMimeMessage();
        try {
            // set mediaType
            MimeMessageHelper helper = new MimeMessageHelper(message, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name());

            Template t = config.getTemplate("slot-email-template.ftl");
            Map<String, Object> map = new HashMap<>();
            map.put("email",slotEmail);
            String html = FreeMarkerTemplateUtils.processTemplateIntoString(t, map);

            helper.setTo(new String[]{slotEmail.getCustomerEmailId(), slotEmail.getOwnerEmailId()});
            helper.setText(html, true);
            helper.setSubject("Slot Details"); //slotEmail.getSubject()
            helper.setFrom("square2squarenotify@gmail.com"); //slotEmail.getFrom()

            sender.send(message);
            response.setMessage("mail send to : " + slotEmail.getCustomerEmailId() +" "+ slotEmail.getOwnerEmailId());
            response.setStatus(Boolean.TRUE);
        }
        catch (MessagingException  | IOException | TemplateException e)
        {
            response.setMessage("Mail Sending failure : "+ "Required data is missing"); //e.getMessage()
            response.setStatus(Boolean.FALSE);
        }
        return response;
        //return null;
    }
}
