package com.stackroute.userservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.annotation.Generated;


@Document
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
    @NonNull
    private String userName;
    @NonNull
    private String city;
    @Id
    private String emailId;
    @NonNull
    private String password;
    @NonNull
    private Long mobileNumber;
    @NonNull
    private String profilePicture;
}
