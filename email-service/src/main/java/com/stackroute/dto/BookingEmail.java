package com.stackroute.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookingEmail {


//    private String ownerEmailId;
//    private String customerEmailId;

//    private String name;
//    private String to;
//    //private String from;
//    private String subject;

    private String ownerEmailId;
    private String customerEmailId;
    private String propertyId;
    private String buildingName;
    private Float price;
    private Address address;

    private enum propertytype {
        Plot,
        Apartment,
        Flats,
        Villas
    };

    private Integer level;

    private enum areaDetails {
        Sq_ft,
        Sq_Yd,
        Sq_mt,
        Acre
    };

    private Double area;

    private enum areaType {
        Built_up,
        saleable,
        carpet,
        plot
    };

    private enum status {
        Booked,
        Available,
        Sold
    };

    private  Double amountPaid;
    private  String paymentTransactionId;
}





