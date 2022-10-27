package com.stackroute.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.dto.Address;
import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.SlotEmail;
import com.stackroute.service.EmailService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

@ContextConfiguration(classes = {EmailController.class})
@ExtendWith(SpringExtension.class)
class EmailControllerTest {
    @Autowired
    private EmailController emailController;

    @MockBean
    private EmailService emailService;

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

    /**
     * Method under test: {@link EmailController#sendSlotEmail(SlotEmail)}
     */
    @Test
    void testSendSlotEmail2() throws Exception {
        when(emailService.sendSlotEmail((SlotEmail) any()))
                .thenReturn(new MailResponse("Not all who wander are lost", true));

        SlotEmail slotEmail = new SlotEmail();
        slotEmail.setAddress("42 Main St");
        slotEmail.setCustomerEmailId("42");
        slotEmail.setDate(null);
        slotEmail.setEndTime("End Time");
        slotEmail.setOwnerEmailId("jane.doe@example.org");
        slotEmail.setPropertyId("42");
        slotEmail.setSlotId("42");
        slotEmail.setStartTime("Start Time");
        String content = (new ObjectMapper()).writeValueAsString(slotEmail);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/sendingslotemail")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(
                        MockMvcResultMatchers.content().string("{\"message\":\"Not all who wander are lost\",\"status\":true}"));
    }

    /**
     * Method under test: {@link EmailController#sendSlotEmail(SlotEmail)}
     */
    @Test
    void testSendSlotEmail() throws Exception {
        SlotEmail slotEmail = new SlotEmail();
        slotEmail.setAddress("42 Main St");
        slotEmail.setCustomerEmailId("42");
        slotEmail.setDate(null);
        slotEmail.setEndTime("End Time");
        slotEmail.setOwnerEmailId("42");
        slotEmail.setPropertyId("42");
        slotEmail.setSlotId("42");
        slotEmail.setStartTime("Start Time");
        String content = (new ObjectMapper()).writeValueAsString(slotEmail);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/sendingslotemail")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400));
    }
}

