package com.stackroute.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
//@NotBlank
public class Address {

    private String propertyNumber;
    private String city;
    private String locality;
//   @NotBlank(message = "state must not be empty")
    private String state;
    private String pincode;

}
