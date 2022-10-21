package com.stackroute.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import lombok.*;

import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class SlotDetails {

    private String slotId;

    private String ownerEmailId;

    private String customerEmailId;

    private String propertyId;

    private String buildingName;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDate bookingDate;

    private String startTime;

    private String EndTime;

    private SlotStatus slotStatus;

    public enum SlotStatus {
        BOOKED,
        AVAILABLE,
        CANCELLED
    }
}
