package com.stackroute.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@AllArgsConstructor
public class BookingEmail {

    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",message = "give the correct email")
    private String ownerEmailId;
    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",message = "give the correct email")
    private String customerEmailId;
   @NotBlank(message = "propertyId must not be empty")
    private String propertyId;
   @NotBlank(message = "buildingName must not be empty")
    private String buildingName;
   //@NotBlank(message = "price must not be empty")
    private Float price;
    //@NotBlank(message = "address must not be empty")
    private Address address;
   // @NotBlank(message = "property type must not be empty")
    private Propertytype propertytype;
  //  @NotBlank(message = "areaDetails must not be empty")
    private AreaDetails areaDetails;
   // @NotBlank(message = "areaType must not be empty")
    private AreaType areaType;
    //@NotBlank(message = "status must not be empty")
    private Status status;

    public enum Propertytype {
        Plot,
        Apartment,
        Flats,
        Villas
    };

    private Integer level;

    public enum AreaDetails {
        Sq_ft,
        Sq_Yd,
        Sq_mt,
        Acre
    };

    private Double area;

    public enum AreaType
    {
        Built_up,
        saleable,
        carpet,
        plot
    };

    public enum Status {
        Booked,
        Available,
        Sold
    };

    private  Double amountPaid;
    private  String paymentTransactionId;
}





