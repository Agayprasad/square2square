package com.stackroute.service;

import com.stackroute.exception.InvalidSlotDetailsException;
import com.stackroute.exception.SlotNotFoundException;
import com.stackroute.model.SlotDetails;

import java.util.List;

public interface SlotService {
	
	 void createSlot(SlotDetails slotDetails) throws InvalidSlotDetailsException;
	 void bookSlot(String slotId, String customerEmailId) throws SlotNotFoundException;
	 List<SlotDetails> getAllAvailableSlot(String propertyId);
	 List<SlotDetails> getAllSlots();
	 List<SlotDetails> getAllBookedSlotsByCustomer(String customerEmailId);
	 List<SlotDetails> getAllBookedSlotsForProperty(String propertyId);
	 void cancelBookedSlot(String slotId) throws SlotNotFoundException;
	 boolean deleteSlot(String slotId);

}
