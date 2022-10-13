package com.stackroute.userservice.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;


@Data
public class AuthRequest {
    @NotBlank
    private String emailId;
    @NotBlank
    private String password;

}
