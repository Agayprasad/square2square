package com.stackroute.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SlotEmail {

    private String ownerEmailId;
    private String customerEmailId;
    private String slotId;
    private LocalDateTime dateAndTime;
    private String timeSlot;
    private String propertyId;
    private Address address;
}
