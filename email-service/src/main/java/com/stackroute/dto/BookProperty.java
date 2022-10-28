package com.stackroute.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookProperty {

    private String propertyId;
    private  double propertyValue;
    private  List<String> propertyImages;
    private  double amountPaid;
    private String ownerEmailId;
    private   String customerEmailId;
    private  Status status;

    //newly added
    private String buildingName;
    private Float price;
    private Address address;
    private Propertytype propertytype;
    private AreaDetails areaDetails;
    private AreaType areaType;

    private Integer level;
    private Double area;


}

