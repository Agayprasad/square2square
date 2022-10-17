package com.stackroute.dto;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    private String propertyNumber;
    private String city;
    private String locality;
    private String state;
    private String pincode;

}
