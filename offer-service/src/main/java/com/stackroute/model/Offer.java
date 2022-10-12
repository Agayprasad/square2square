package com.stackroute.model;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@Document
@NoArgsConstructor
@AllArgsConstructor
    public class Offer {
@Id
private String offerId;
    private String offerType;
    private String validity;
    private String offerImages;
    private String couponCode;
    private String termsAndConditions;




}
