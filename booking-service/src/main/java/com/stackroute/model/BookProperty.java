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
@AllArgsConstructor
@Document(collection = "New")
@Builder
public class BookProperty {

    @Id private String propertyId;
    private  double propertyValue;
    private  List<String> propertyImages;
    private  double amountPaid;
    private String ownerEmailId;
    private   String customerEmailId;
    private  Status status;

}

