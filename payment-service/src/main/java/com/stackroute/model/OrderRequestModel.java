package com.stackroute.model;

import lombok.*;

import java.math.BigInteger;

import javax.persistence.*;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestModel {

    @Id
    private String emailId;
    private String transactionId;
    private ModeOfPayment modeOfPayment;
    @ManyToOne
    @JoinColumn(name="cardNumber")
    private CardDetails cardDetails;
    private String orderId;
    private BigInteger amount;



}