package com.stackroute.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.stackroute.exception.InvalidSlotDetailsException;
import com.stackroute.exception.SlotNotFoundException;
import com.stackroute.model.SlotStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stackroute.model.SlotDetails;
import com.stackroute.repository.SlotRepository;

@Service
@Slf4j
public class SlotServiceImpl implements SlotService {
	
	@Autowired
	private SlotRepository slotRepository;

	@Override
	public void createSlot(SlotDetails slotDetails) throws InvalidSlotDetailsException {
		try {
			if(!slotDetails.getBookingDate().isBefore(LocalDate.now())  &&
					slotDetails.getPropertyId() != null &&
					slotDetails.getBuildingName() != null &&
					slotDetails.getOwnerEmailId() != null &&
					slotDetails.getBookingDate() != null &&
					slotDetails.getStartTime() != null &&
					slotDetails.getEndTime() != null ){
					slotRepository.save(slotDetails);
					log.info("Slot Created Successfully for the property: "+slotDetails.getBuildingName());
			}
			else
				throw new InvalidSlotDetailsException("Users entered data is invalid");
		}
		catch (IllegalArgumentException e) {
			throw new InvalidSlotDetailsException("One of the data might be null or correct date has bot been entered "+ e.getMessage());
		}
	}

	@Override
	public void bookSlot(String slotId, String customerEmailId) throws SlotNotFoundException{

		try {
			SlotDetails slotDetails = slotRepository.findById(slotId).get();
			if(slotDetails != null && slotDetails.getSlotStatus().equals(SlotStatus.AVAILABLE)) {
				slotDetails.setSlotStatus(SlotStatus.BOOKED);
				slotDetails.setCustomerEmailId(customerEmailId);
				slotRepository.save(slotDetails);
				log.info("Slot booked for property: " + slotDetails.getBuildingName());
			}
			else
				throw new SlotNotFoundException("Slot details not found");
		}
		catch(IllegalArgumentException e) {
			throw new SlotNotFoundException("Entered slot Id does not exist");
		}
	}

	@Override
	public List<SlotDetails> getAvailableSlot(String buildingName) throws SlotNotFoundException{
		List<SlotDetails> bookedSlotDetails = new ArrayList();
		for(SlotDetails s : getAllSlots())
			if(s.getSlotStatus() == SlotStatus.AVAILABLE && s.getBuildingName().equalsIgnoreCase(buildingName))
				bookedSlotDetails.add(s);
		return bookedSlotDetails;
	}

	@Override
	public List<SlotDetails> getAllBookedSlotsByCustomer(String customerEmailId) {
		List<SlotDetails> bookedSlotDetails = new ArrayList();
		for(SlotDetails s : getAllSlots()) {
			if (s.getSlotStatus().equals(SlotStatus.BOOKED) && s.getCustomerEmailId().equalsIgnoreCase(customerEmailId)) {
				bookedSlotDetails.add(s);
				log.info("value adding to the list: " + s);
			}
		}

		return bookedSlotDetails;
	}

	@Override
	public List<SlotDetails> getAllSlots() {

		log.info("Inside getAllSlots Method to get all slots: "+slotRepository.findAll());
		return slotRepository.findAll();
	}


}
