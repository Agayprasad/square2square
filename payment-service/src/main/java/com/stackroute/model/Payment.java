package com.stackroute.model;

import java.math.BigInteger;

import javax.persistence.*;

//import org.springframework.data.mongodb.core.mapping.Document;


//@Document(collection = "PaymentInfoModel")
@Entity
@Table
public class Payment {

    private String paymentId;
    private String modeOfPayment;
    private BigInteger amount;

    @Id
    private int bookingId;
    private String userEmail;
    private String paymentStatus;

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String razorpayOrderId) {
        this.paymentId = razorpayOrderId;
    }

    public String getModeOfPayment() {
        return modeOfPayment;
    }

    public void setModeOfPayment(String modeOfPayment) {
        this.modeOfPayment = modeOfPayment;
    }

    public BigInteger getAmount() {
        return amount;
    }

    public void setAmount(BigInteger bigInteger) {
        this.amount = bigInteger;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Payment(String paymentId, String modeOfPayment, BigInteger amount, int bookingId, String userEmail,
                   String paymentStatus) {
        super();
        this.paymentId = paymentId;
        this.modeOfPayment = modeOfPayment;
        this.amount = amount;
        this.bookingId = bookingId;
        this.userEmail = userEmail;
        this.paymentStatus = paymentStatus;
    }

    public Payment() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    public String toString() {
        return "PaymentInfoModel [paymentId=" + paymentId + ", modeOfPayment=" + modeOfPayment + ", amount=" + amount
                + ", bookingId=" + bookingId + ", userEmail=" + userEmail + ", paymentStatus=" + paymentStatus + "]";
    }

}