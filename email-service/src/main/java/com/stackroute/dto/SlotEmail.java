package com.stackroute.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SlotEmail {

    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",message = "give the correct email")
    private String ownerEmailId;
    private String customerEmailId;
//    @NotNull(message = "slotId cannot be Null")
    @NotBlank(message = "slotId must not be empty")
    private String slotId;
    //@NotBlank(message = "dateAndTime must not be empty")
    private LocalDate date;
    @NotBlank(message = "startTime must not be empty")
    private String startTime;
    @NotBlank(message = "endTime must not be empty")
    private String endTime;
    @NotBlank(message = "propertyId must not be empty")
    private String propertyId;
    //@NotBlank(message = "Address must not be empty")
    private String address;

}
