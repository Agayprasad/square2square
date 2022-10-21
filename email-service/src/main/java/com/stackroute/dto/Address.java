package com.stackroute.dto;


import lombok.*;

import javax.validation.constraints.NotBlank;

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
