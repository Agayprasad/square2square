package com.stackroute.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.model.CardDetails;
import com.stackroute.model.ModeOfPayment;
import com.stackroute.model.OrderRequestModel;
import com.stackroute.model.Payment;
import com.stackroute.service.PaymentService;

import java.math.BigInteger;
import java.util.Optional;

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

@ContextConfiguration(classes = {PaymentController.class})
@ExtendWith(SpringExtension.class)
class PaymentControllerTest {
    @Autowired
    private PaymentController paymentController;

    @MockBean
    private PaymentService paymentService;


    @Test
    void testCreateOrder() throws Exception {
        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardHolderName("Card Holder Name");
        cardDetails.setCardNumber("42");
        cardDetails.setCvv("Cvv");
        cardDetails.setExpiryMonth(1);
        cardDetails.setExpiryYear(1);

        OrderRequestModel orderRequestModel = new OrderRequestModel();
        orderRequestModel.setAmount(BigInteger.valueOf(42L));
        orderRequestModel.setCardDetails(cardDetails);
        orderRequestModel.setEmailId("42");
        orderRequestModel.setModeOfPayment(ModeOfPayment.EMI);
        orderRequestModel.setOrderId("42");
        orderRequestModel.setTransactionId("42");
        String content = (new ObjectMapper()).writeValueAsString(orderRequestModel);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v5")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(405));
    }

    @Test
    void testDeletepaymentmathod() throws Exception {
        doNothing().when(paymentService).deletePayment((String) any());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/api/v5/{id}", "42");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }


    @Test
    void testDeletepaymentmathod2() throws Exception {
        doNothing().when(paymentService).deletePayment((String) any());
        MockHttpServletRequestBuilder deleteResult = MockMvcRequestBuilders.delete("/api/v5/{id}", "42");
        deleteResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(deleteResult)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }


    @Test
    void testGetPayments() throws Exception {
        Payment payment = new Payment();
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        Optional<Payment> ofResult = Optional.of(payment);
        when(paymentService.getPayment((String) any())).thenReturn(ofResult);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v5/{id}", "42");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"paymentId\":\"42\",\"modeOfPayment\":\"Mode Of Payment\",\"amount\":42,\"bookingId\":\"42\",\"userEmail\":\"jane.doe"
                                        + "@example.org\",\"paymentStatus\":\"Payment Status\"}"));
    }


    @Test
    void testUpdateOrder() throws Exception {
        Payment payment = new Payment();
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        Optional<Payment> ofResult = Optional.of(payment);
        when(paymentService.updatePayment((String) any(), (String) any())).thenReturn(ofResult);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/api/v5/{id}/{status}", "42",
                "Status");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"paymentId\":\"42\",\"modeOfPayment\":\"Mode Of Payment\",\"amount\":42,\"bookingId\":\"42\",\"userEmail\":\"jane.doe"
                                        + "@example.org\",\"paymentStatus\":\"Payment Status\"}"));
    }


    @Test
    void testWelcome() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v5/");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Payment Service "));
    }


    @Test
    void testWelcome2() throws Exception {
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v5/");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(paymentController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Payment Service "));
    }
}

