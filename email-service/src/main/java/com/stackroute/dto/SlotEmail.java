package com.stackroute.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SlotEmail {

    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",message = "give the correct email")
    private String ownerEmailId;
    private String customerEmailId;
//    @NotNull(message = "slotId cannot be Null")
    @NotBlank(message = "slotId must not be empty")
    private String slotId;
    //@NotBlank(message = "dateAndTime must not be empty")
    private LocalDateTime dateAndTime;
    @NotBlank(message = "timeslot must not be empty")
    private String timeSlot;
    @NotBlank(message = "propertyId must not be empty")
    private String propertyId;
    //@NotBlank(message = "Address must not be empty")
    private Address address;
}
