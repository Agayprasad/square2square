package com.stackroute.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.dto.Address;
import com.stackroute.dto.AreaDetails;
import com.stackroute.dto.AreaType;
import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.MailResponse;
import com.stackroute.dto.Propertytype;
import com.stackroute.dto.SlotEmail;
import com.stackroute.dto.Status;
import com.stackroute.service.EmailService;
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

@ContextConfiguration(classes = {EmailController.class})
@ExtendWith(SpringExtension.class)
class EmailControllerTest {
    @Autowired
    private EmailController emailController;

    @MockBean
    private EmailService emailService;

    /**
     * Method under test: {@link EmailController#sendBookingEmail(BookingEmail)}
     */
    @Test
    void testSendBookingEmail() throws Exception {
        BookingEmail bookingEmail = new BookingEmail();
        bookingEmail.setAddress(new Address("42", "Oxford", "Locality", "MD", "Pincode"));
        bookingEmail.setAmountPaid(10.0d);
        bookingEmail.setArea(10.0d);
        bookingEmail.setAreaDetails(AreaDetails.Sq_ft);
        bookingEmail.setAreaType(AreaType.Built_up);
        bookingEmail.setBuildingName("Building Name");
        bookingEmail.setCustomerEmailId("42");
        bookingEmail.setLevel(1);
        bookingEmail.setOwnerEmailId("42");
        bookingEmail.setPrice(10.0f);
        bookingEmail.setPropertyId("42");
        bookingEmail.setPropertytype(Propertytype.Plot);
        bookingEmail.setStatus(Status.Booked);
        String content = (new ObjectMapper()).writeValueAsString(bookingEmail);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v7/sendingbookingemail")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400));
    }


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
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v7/sendingslotemail")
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
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v7/sendingslotemail")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400));
    }


    @Test
    void testWelcome() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v7/");
        MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Email Service "));
    }


    @Test
    void testWelcome2() throws Exception {
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v7/");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(emailController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Email Service "));
    }
}

