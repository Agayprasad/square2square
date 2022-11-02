package com.stackroute.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor

@Document(collection = "property")

public class Property {
     @Id
    private String propertyId;

    private String emailId;

    private String buildingName;

    private float price;

    public enum PropertyType {Plot,
        Apartment,
        Flats,
        Villas};
    private PropertyType propertyType;


    private int numberOfRooms;

    private int level;

    public enum AreaDetails {Sq_ft,
        Sq_Yd,
        Sq_mt,
        Acre};
    private AreaDetails areaDetails;

    public enum Status {booked,available,sold};
    private Status status;

    private double area;



    private List<String> propertyImages;



    private Address address;
}
