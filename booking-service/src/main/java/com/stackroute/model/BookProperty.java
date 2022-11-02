package com.stackroute.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Data
@NoArgsConstructor
<<<<<<< HEAD
@AllArgsConstructor
@Document(collection = "New")
@Builder
=======
@Document
>>>>>>> 1418148b73d28467f187860b0b9dbfd6258fe1c9
public class BookProperty {

    @Id private String propertyId;
    private  double propertyValue;
    private  double amountPaid;
    private String ownerEmailId;
    private   String customerEmailId;
    private  Status status;
    private  List<String> propertyImages;


    //newly added
    private String buildingName;
    private Float price;
    private Address address;
    private Propertytype propertytype;
    private AreaDetails areaDetails;
    private AreaType areaType;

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

    private enum AreaType
    {
        Built_up,
        saleable,
        carpet,
        plot
    };


}

