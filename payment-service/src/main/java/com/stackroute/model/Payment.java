package com.stackroute.model;

import lombok.Data;

import java.math.BigInteger;

import javax.persistence.*;

//import org.springframework.data.mongodb.core.mapping.Document;


//@Document(collection = "PaymentInfoModel")
@Entity
@Table
@Data
public class Payment {

    private String paymentId;
    private String modeOfPayment;
    private BigInteger amount;

    @Id
    private String bookingId;
    private String userEmail;
    private String paymentStatus;


}