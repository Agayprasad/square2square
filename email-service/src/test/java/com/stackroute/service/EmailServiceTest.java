package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.stackroute.dto.Address;
import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotEmail;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.ByteArrayInputStream;

import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

@ContextConfiguration(classes = {EmailService.class})
@ExtendWith(SpringExtension.class)
class EmailServiceTest {
    @MockBean
    private Configuration configuration;

    @Autowired
    private EmailService emailService;

    @MockBean
    private JavaMailSender javaMailSender;

    /**
     * Method under test: {@link EmailService#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    void testSendBookingEmail() throws IOException, MailException {
        when(configuration.getTemplate((String) any())).thenReturn(new Template("Name", new StringReader("foo")));
        doNothing().when(javaMailSender).send((MimeMessage) any());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        ConcurrentModel model = new ConcurrentModel();
        MailResponse actualSendBookingEmailResult = emailService.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d, 10.0d,
                        "42"));
        assertEquals("mail send to : 42 42", actualSendBookingEmailResult.getMessage());
        assertTrue(actualSendBookingEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(javaMailSender).createMimeMessage();
        verify(javaMailSender).send((MimeMessage) any());
    }

    /**
     * Method under test: {@link EmailService#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendBookingEmail2() throws IOException, MailException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.service.EmailService.sendBookingEmail(EmailService.java:42)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(null);
        doNothing().when(javaMailSender).send((MimeMessage) any());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        ConcurrentModel model = new ConcurrentModel();
        emailService.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d,
                        10.0d, "42"));
    }

    /**
     * Method under test: {@link EmailService#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    void testSendBookingEmail3() throws TemplateException, IOException, MailException {
        Template template = mock(Template.class);
        doNothing().when(template).process((Object) any(), (Writer) any());
        when(configuration.getTemplate((String) any())).thenReturn(template);
        doNothing().when(javaMailSender).send((MimeMessage) any());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        ConcurrentModel model = new ConcurrentModel();
        MailResponse actualSendBookingEmailResult = emailService.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d,
                        10.0d, "42"));
        assertEquals("mail send to : 42 42", actualSendBookingEmailResult.getMessage());
        assertTrue(actualSendBookingEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(template).process((Object) any(), (Writer) any());
        verify(javaMailSender).createMimeMessage();
        verify(javaMailSender).send((MimeMessage) any());
    }

    /**
     * Method under test: {@link EmailService#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendBookingEmail4() throws IOException, MailException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.service.EmailService.sendBookingEmail(EmailService.java:39)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(mock(Template.class));
        doNothing().when(javaMailSender).send((MimeMessage) any());
        when(javaMailSender.createMimeMessage()).thenReturn(null);
        ConcurrentModel model = new ConcurrentModel();
        emailService.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d,
                        10.0d, "42"));
    }

    /**
     * Method under test: {@link EmailService#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    void testSendBookingEmail5() throws TemplateException, IOException, MessagingException, MailException {
        Template template = mock(Template.class);
        doThrow(new IOException()).when(template).process((Object) any(), (Writer) any());
        when(configuration.getTemplate((String) any())).thenReturn(template);
        doNothing().when(javaMailSender).send((MimeMessage) any());
        when(javaMailSender.createMimeMessage())
                .thenReturn(new MimeMessage((Session) null, new ByteArrayInputStream("AAAAAAAA".getBytes("UTF-8"))));
        ConcurrentModel model = new ConcurrentModel();
        MailResponse actualSendBookingEmailResult = emailService.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d,
                        10.0d, "42"));
        assertEquals("Mail Sending failure : Required data is missing", actualSendBookingEmailResult.getMessage());
        assertFalse(actualSendBookingEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(template).process((Object) any(), (Writer) any());
        verify(javaMailSender).createMimeMessage();
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendSlotEmail() throws IOException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:769)
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:728)
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:705)
        //       at com.stackroute.service.EmailService.sendSlotEmail(EmailService.java:79)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(new Template("Name", new StringReader("foo")));
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        emailService.sendSlotEmail(new SlotEmail());
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    void testSendSlotEmail2() throws IOException {
        when(configuration.getTemplate((String) any())).thenThrow(new IOException());
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        MailResponse actualSendSlotEmailResult = emailService.sendSlotEmail(new SlotEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendSlotEmailResult.getMessage());
        assertFalse(actualSendSlotEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(javaMailSender).createMimeMessage();
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendSlotEmail3() throws IOException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.service.EmailService.sendSlotEmail(EmailService.java:77)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(null);
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        emailService.sendSlotEmail(new SlotEmail());
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendSlotEmail4() throws IOException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:769)
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:728)
        //       at javax.mail.internet.InternetAddress.parse(InternetAddress.java:705)
        //       at com.stackroute.service.EmailService.sendSlotEmail(EmailService.java:79)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(mock(Template.class));
        when(javaMailSender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        emailService.sendSlotEmail(new SlotEmail());
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendSlotEmail5() throws IOException {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.service.EmailService.sendSlotEmail(EmailService.java:72)
        //   See https://diff.blue/R013 to resolve this issue.

        when(configuration.getTemplate((String) any())).thenReturn(mock(Template.class));
        when(javaMailSender.createMimeMessage()).thenReturn(null);
        emailService.sendSlotEmail(new SlotEmail());
    }

    /**
     * Method under test: {@link EmailService#sendSlotEmail(SlotEmail)}
     */
    @Test
    void testSendSlotEmail6() throws TemplateException, IOException, MessagingException {
        Template template = mock(Template.class);
        doThrow(new IOException()).when(template).process((Object) any(), (Writer) any());
        when(configuration.getTemplate((String) any())).thenReturn(template);
        when(javaMailSender.createMimeMessage())
                .thenReturn(new MimeMessage((Session) null, new ByteArrayInputStream("AAAAAAAA".getBytes("UTF-8"))));
        MailResponse actualSendSlotEmailResult = emailService.sendSlotEmail(new SlotEmail());
        assertEquals("Mail Sending failure : Required data is missing", actualSendSlotEmailResult.getMessage());
        assertFalse(actualSendSlotEmailResult.isStatus());
        verify(configuration).getTemplate((String) any());
        verify(template).process((Object) any(), (Writer) any());
        verify(javaMailSender).createMimeMessage();
    }
}

