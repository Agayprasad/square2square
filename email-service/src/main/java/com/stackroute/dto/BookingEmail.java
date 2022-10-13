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
    private Propertytype propertytype;
    private AreaDetails areaDetails;
    private AreaType areaType;
    private Status status;


    private enum Propertytype {
        Plot,
        Apartment,
        Flats,
        Villas
    };

    private Integer level;

    private enum AreaDetails {
        Sq_ft,
        Sq_Yd,
        Sq_mt,
        Acre
    };

    private Double area;

    private enum AreaType {
        Built_up,
        saleable,
        carpet,
        plot
    };

    private enum Status {
        Booked,
        Available,
        Sold
    };

    private  Double amountPaid;
    private  String paymentTransactionId;
}





