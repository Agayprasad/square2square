package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotEmail;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.ByteArrayInputStream;

import java.io.IOException;
import java.io.Writer;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {EmailService.class})
@ExtendWith(SpringExtension.class)
class EmailServiceTest {
    @MockBean
    private Configuration configuration;

    @Autowired
    private EmailService emailService;

    @MockBean
    private JavaMailSender javaMailSender;

    @Test
    void testSendBookingEmail1() throws IOException {
        when(configuration.getTemplate((String) any())).thenThrow(new IOException());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        MailResponse actualSendBookingEmailResult = emailService.sendBookingEmail(new BookingEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendBookingEmailResult.getMessage());
        assertFalse(actualSendBookingEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(javaMailSender).createMimeMessage();
    }

    @Test
    void testSendBookingEmail2() throws TemplateException, IOException, MessagingException {
        Template template = mock(Template.class);
        doThrow(new IOException()).when(template).process((Object) any(), (Writer) any());
        when(configuration.getTemplate((String) any())).thenReturn(template);
        when(javaMailSender.createMimeMessage())
                .thenReturn(new MimeMessage((Session) null, new ByteArrayInputStream("Hello".getBytes("UTF-8"))));
        MailResponse actualSendBookingEmailResult = emailService.sendBookingEmail(new BookingEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendBookingEmailResult.getMessage());
        assertFalse(actualSendBookingEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(template).process((Object) any(), (Writer) any());
        verify(javaMailSender).createMimeMessage();
    }

    @Test
    void testSendSlotEmail1() throws IOException {
        when(configuration.getTemplate((String) any())).thenThrow(new IOException());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        MailResponse actualSendSlotEmailResult = emailService.sendSlotEmail(new SlotEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendSlotEmailResult.getMessage());
        assertFalse(actualSendSlotEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(javaMailSender).createMimeMessage();
    }
    @Test
    void testSendSlotEmail2() throws TemplateException, IOException, MessagingException {
        Template template = mock(Template.class);
        doThrow(new IOException()).when(template).process((Object) any(), (Writer) any());
        when(configuration.getTemplate((String) any())).thenReturn(template);
        when(javaMailSender.createMimeMessage())
                .thenReturn(new MimeMessage((Session) null, new ByteArrayInputStream("Hello".getBytes("UTF-8"))));
        MailResponse actualSendSlotEmailResult = emailService.sendSlotEmail(new SlotEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendSlotEmailResult.getMessage());
        assertFalse(actualSendSlotEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(template).process((Object) any(), (Writer) any());
        verify(javaMailSender).createMimeMessage();
    }
}

