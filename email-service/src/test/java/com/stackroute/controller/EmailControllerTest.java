package com.stackroute.controller;

import static org.mockito.Mockito.mock;

import com.stackroute.dto.Address;
import com.stackroute.dto.BookingEmail;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

class EmailControllerTest {
    /**
     * Method under test: {@link EmailController#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendBookingEmail() {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.controller.EmailController.sendBookingEmail(EmailController.java:27)
        //   See https://diff.blue/R013 to resolve this issue.

        EmailController emailController = new EmailController();
        ConcurrentModel model = new ConcurrentModel();
        emailController.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f,
                        new Address("42", "Oxford", "Locality", "MD", "Pincode"), BookingEmail.Propertytype.Plot,
                        BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up, BookingEmail.Status.Booked, 1, 10.0d, 10.0d,
                        "42"));
    }

    /**
     * Method under test: {@link EmailController#sendBookingEmail(Model, BookingEmail)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testSendBookingEmail2() {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at com.stackroute.controller.EmailController.sendBookingEmail(EmailController.java:27)
        //   See https://diff.blue/R013 to resolve this issue.

        EmailController emailController = new EmailController();
        ConcurrentModel model = new ConcurrentModel();
        emailController.sendBookingEmail(model,
                new BookingEmail("42", "42", "42", "Building Name", 10.0f, mock(Address.class),
                        BookingEmail.Propertytype.Plot, BookingEmail.AreaDetails.Sq_ft, BookingEmail.AreaType.Built_up,
                        BookingEmail.Status.Booked, 1, 10.0d, 10.0d, "42"));
    }
}

