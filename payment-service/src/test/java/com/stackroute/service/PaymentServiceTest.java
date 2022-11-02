package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.razorpay.RazorpayException;
import com.stackroute.model.CardDetails;
import com.stackroute.model.ModeOfPayment;
import com.stackroute.model.OrderRequestModel;
import com.stackroute.model.Payment;
import com.stackroute.repository.PaymentRepoDao;

import java.math.BigInteger;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {PaymentService.class})
@ExtendWith(SpringExtension.class)
class PaymentServiceTest {
    @MockBean
    private PaymentRepoDao paymentRepoDao;

    @Autowired
    private PaymentService paymentService;


    @Test
    @Disabled("TODO: Complete this test")
    void testMakePayment() throws RazorpayException {
        // TODO: Complete this test.
        //   Reason: R011 Sandboxing policy violation.
        //   Diffblue Cover ran code in your project that tried
        //     to access the network.
        //   Diffblue Cover's default sandboxing policy disallows this in order to prevent
        //   your code from damaging your system environment.
        //   See https://diff.blue/R011 to resolve this issue.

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
        paymentService.makePayment(orderRequestModel);
    }


    @Test
    @Disabled("TODO: Complete this test")
    void testMakePayment2() throws RazorpayException {


        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardHolderName("Card Holder Name");
        cardDetails.setCardNumber("42");
        cardDetails.setCvv("Cvv");
        cardDetails.setExpiryMonth(1);
        cardDetails.setExpiryYear(1);
        CardDetails cardDetails1 = new CardDetails();

        OrderRequestModel orderRequestModel = new OrderRequestModel("42", "42", ModeOfPayment.EMI, cardDetails1, "42",
                BigInteger.valueOf(42L));
        orderRequestModel.setAmount(BigInteger.valueOf(42L));
        orderRequestModel.setCardDetails(cardDetails);
        orderRequestModel.setEmailId("42");
        orderRequestModel.setModeOfPayment(ModeOfPayment.EMI);
        orderRequestModel.setOrderId("42");
        orderRequestModel.setTransactionId("42");
        paymentService.makePayment(orderRequestModel);
    }


    @Test
    @Disabled("TODO: Complete this test")
    void testMakePayment3() throws RazorpayException {

        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardHolderName("Card Holder Name");
        cardDetails.setCardNumber("42");
        cardDetails.setCvv("Cvv");
        cardDetails.setExpiryMonth(1);
        cardDetails.setExpiryYear(1);
        OrderRequestModel orderRequestModel = mock(OrderRequestModel.class);
        when(orderRequestModel.getAmount()).thenReturn(BigInteger.valueOf(42L));
        doNothing().when(orderRequestModel).setAmount((BigInteger) any());
        doNothing().when(orderRequestModel).setCardDetails((CardDetails) any());
        doNothing().when(orderRequestModel).setEmailId((String) any());
        doNothing().when(orderRequestModel).setModeOfPayment((ModeOfPayment) any());
        doNothing().when(orderRequestModel).setOrderId((String) any());
        doNothing().when(orderRequestModel).setTransactionId((String) any());
        orderRequestModel.setAmount(BigInteger.valueOf(42L));
        orderRequestModel.setCardDetails(cardDetails);
        orderRequestModel.setEmailId("42");
        orderRequestModel.setModeOfPayment(ModeOfPayment.EMI);
        orderRequestModel.setOrderId("42");
        orderRequestModel.setTransactionId("42");
        paymentService.makePayment(orderRequestModel);
    }


    @Test
    @Disabled("TODO: Complete this test")
    void testMakePayment4() throws RazorpayException {

        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardHolderName("Card Holder Name");
        cardDetails.setCardNumber("42");
        cardDetails.setCvv("Cvv");
        cardDetails.setExpiryMonth(1);
        cardDetails.setExpiryYear(1);
        OrderRequestModel orderRequestModel = mock(OrderRequestModel.class);
        when(orderRequestModel.getAmount()).thenReturn(null);
        doNothing().when(orderRequestModel).setAmount((BigInteger) any());
        doNothing().when(orderRequestModel).setCardDetails((CardDetails) any());
        doNothing().when(orderRequestModel).setEmailId((String) any());
        doNothing().when(orderRequestModel).setModeOfPayment((ModeOfPayment) any());
        doNothing().when(orderRequestModel).setOrderId((String) any());
        doNothing().when(orderRequestModel).setTransactionId((String) any());
        orderRequestModel.setAmount(BigInteger.valueOf(42L));
        orderRequestModel.setCardDetails(cardDetails);
        orderRequestModel.setEmailId("42");
        orderRequestModel.setModeOfPayment(ModeOfPayment.EMI);
        orderRequestModel.setOrderId("42");
        orderRequestModel.setTransactionId("42");
        paymentService.makePayment(orderRequestModel);
    }

    @Test
    void testGetPayment() {
        Payment payment = new Payment();
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        Optional<Payment> ofResult = Optional.of(payment);
        when(paymentRepoDao.findById((String) any())).thenReturn(ofResult);
        Optional<Payment> actualPayment = paymentService.getPayment("42");
        assertSame(ofResult, actualPayment);
        assertTrue(actualPayment.isPresent());
        assertEquals("42", actualPayment.get().getAmount().toString());
        verify(paymentRepoDao).findById((String) any());
    }

    @Test
    void testUpdatePayment() {
        Payment payment = new Payment();
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        Optional<Payment> ofResult = Optional.of(payment);

        Payment payment1 = new Payment();
        payment1.setAmount(BigInteger.valueOf(42L));
        payment1.setBookingId("42");
        payment1.setModeOfPayment("Mode Of Payment");
        payment1.setPaymentId("42");
        payment1.setPaymentStatus("Payment Status");
        payment1.setUserEmail("jane.doe@example.org");
        when(paymentRepoDao.save((Payment) any())).thenReturn(payment1);
        when(paymentRepoDao.findById((String) any())).thenReturn(ofResult);
        Optional<Payment> actualUpdatePaymentResult = paymentService.updatePayment("42", "Status");
        assertTrue(actualUpdatePaymentResult.isPresent());
        Payment getResult = actualUpdatePaymentResult.get();
        assertEquals("Status", getResult.getPaymentStatus());
        assertEquals("42", getResult.getAmount().toString());
        verify(paymentRepoDao).save((Payment) any());
        verify(paymentRepoDao).findById((String) any());
    }

    @Test
    void testUpdatePayment2() {
        Payment payment = mock(Payment.class);
        doNothing().when(payment).setAmount((BigInteger) any());
        doNothing().when(payment).setBookingId((String) any());
        doNothing().when(payment).setModeOfPayment((String) any());
        doNothing().when(payment).setPaymentId((String) any());
        doNothing().when(payment).setPaymentStatus((String) any());
        doNothing().when(payment).setUserEmail((String) any());
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        Optional<Payment> ofResult = Optional.of(payment);

        Payment payment1 = new Payment();
        payment1.setAmount(BigInteger.valueOf(42L));
        payment1.setBookingId("42");
        payment1.setModeOfPayment("Mode Of Payment");
        payment1.setPaymentId("42");
        payment1.setPaymentStatus("Payment Status");
        payment1.setUserEmail("jane.doe@example.org");
        when(paymentRepoDao.save((Payment) any())).thenReturn(payment1);
        when(paymentRepoDao.findById((String) any())).thenReturn(ofResult);
        assertTrue(paymentService.updatePayment("42", "Status").isPresent());
        verify(paymentRepoDao).save((Payment) any());
        verify(paymentRepoDao).findById((String) any());
        verify(payment).setAmount((BigInteger) any());
        verify(payment).setBookingId((String) any());
        verify(payment).setModeOfPayment((String) any());
        verify(payment).setPaymentId((String) any());
        verify(payment, atLeast(1)).setPaymentStatus((String) any());
        verify(payment).setUserEmail((String) any());
    }

    @Test
    @Disabled("TODO: Complete this test")
    void testUpdatePayment3() {

        Payment payment = new Payment();
        payment.setAmount(BigInteger.valueOf(42L));
        payment.setBookingId("42");
        payment.setModeOfPayment("Mode Of Payment");
        payment.setPaymentId("42");
        payment.setPaymentStatus("Payment Status");
        payment.setUserEmail("jane.doe@example.org");
        when(paymentRepoDao.save((Payment) any())).thenReturn(payment);
        when(paymentRepoDao.findById((String) any())).thenReturn(Optional.empty());
        Payment payment1 = mock(Payment.class);
        doNothing().when(payment1).setAmount((BigInteger) any());
        doNothing().when(payment1).setBookingId((String) any());
        doNothing().when(payment1).setModeOfPayment((String) any());
        doNothing().when(payment1).setPaymentId((String) any());
        doNothing().when(payment1).setPaymentStatus((String) any());
        doNothing().when(payment1).setUserEmail((String) any());
        payment1.setAmount(BigInteger.valueOf(42L));
        payment1.setBookingId("42");
        payment1.setModeOfPayment("Mode Of Payment");
        payment1.setPaymentId("42");
        payment1.setPaymentStatus("Payment Status");
        payment1.setUserEmail("jane.doe@example.org");
        paymentService.updatePayment("42", "Status");
    }


    @Test
    void testDeletePayment() {
        doNothing().when(paymentRepoDao).deleteById((String) any());
        paymentService.deletePayment("42");
        verify(paymentRepoDao).deleteById((String) any());
    }
}

