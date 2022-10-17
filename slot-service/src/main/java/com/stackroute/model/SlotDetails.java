package com.stackroute.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import lombok.*;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;



@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Document
public class SlotDetails {

	@Id
	@NonNull
	private String slotId;
	@NonNull
	private String ownerEmailId;
	private String customerEmailId;
	@NonNull
	private String propertyId;
	@NonNull
	private String buildingName;
	@NonNull
	@JsonDeserialize(using = LocalDateDeserializer.class)
	@JsonSerialize(using = LocalDateSerializer.class)
	private LocalDate bookingDate;
	@NonNull
	private String startTime;
	@NonNull
	private String EndTime;
	@NonNull
	private SlotStatus slotStatus;
}
