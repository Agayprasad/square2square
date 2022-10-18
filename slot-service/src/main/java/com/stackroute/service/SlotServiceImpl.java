package com.stackroute.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.stackroute.config.Producer;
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

	@Autowired
	Producer producer;

	@Override
	public void createSlot(SlotDetails slotDetails) throws InvalidSlotDetailsException {

			if(!slotDetails.getBookingDate().isBefore(LocalDate.now()) && slotDetails.getBuildingName() != null && slotDetails.getBookingDate() != null && slotDetails.getSlotStatus() != null &&
					slotDetails.getStartTime() != null && slotDetails.getEndTime() != null && slotDetails.getOwnerEmailId() != null) {
				slotRepository.save(slotDetails);
				log.info("Slot Created Successfully for the property visit");
			}
			else
				throw new InvalidSlotDetailsException("Users entered data is invalid or date entered is before the current date");
	}

	@Override
	public void bookSlot(String slotId, String customerEmailId) throws SlotNotFoundException{

			SlotDetails slotDetails = slotRepository.findById(slotId).get();
			if(slotDetails != null && slotDetails.getSlotStatus().equals(SlotStatus.AVAILABLE)) {
				slotDetails.setSlotStatus(SlotStatus.BOOKED);
				slotDetails.setCustomerEmailId(customerEmailId);
				slotRepository.save(slotDetails);
				log.info("Slot booked Successfully for the property visit");
				producer.sendMessageToRabbitMq(slotDetails);
				log.info("Sending message to rabbitmq...");
			}
			else
				throw new SlotNotFoundException("Slot details not found or Error occured due to invalid data or check the slot status before booking");
	}

	@Override
	public List<SlotDetails> getAllAvailableSlot(String propertyId){
			List<SlotDetails> bookedSlotDetails = new ArrayList();
			for(SlotDetails s : getAllSlots()) {
				if(s.getSlotStatus().equals(SlotStatus.AVAILABLE) && s.getPropertyId().equals(propertyId))
					bookedSlotDetails.add(s);
			}
			log.info("Getting all available slot details for property visit");
			return bookedSlotDetails;
	}

	@Override
	public List<SlotDetails> getAllBookedSlotsByCustomer(String customerEmailId) {
		List<SlotDetails> bookedSlotDetails = new ArrayList();
		for(SlotDetails s : getAllSlots()) {
			if (s.getSlotStatus().equals(SlotStatus.BOOKED) && s.getCustomerEmailId().equalsIgnoreCase(customerEmailId)) {
				bookedSlotDetails.add(s);
			}
		}
		log.info("Getting all the booked slot by customer for the property visit");
		return bookedSlotDetails;
	}

	@Override
	public List<SlotDetails> getAllBookedSlotsForProperty(String propertyId) {
		List<SlotDetails> bookedSlotDetails = new ArrayList();
		for(SlotDetails s : getAllSlots()) {
			if(s.getSlotStatus() == SlotStatus.BOOKED && s.getPropertyId().equals(propertyId))
				bookedSlotDetails.add(s);
		}
		log.info("Getting all the booked slot details for the particular property: ");
		return bookedSlotDetails;
	}

	@Override
	public void cancelBookedSlot(String slotId) throws SlotNotFoundException{

			SlotDetails slotDetails = slotRepository.findById(slotId).get();
			if(slotDetails != null && slotDetails.getSlotStatus() == SlotStatus.BOOKED) {
				slotDetails.setSlotStatus(SlotStatus.CANCELLED);
				slotRepository.save(slotDetails);
				log.info("Booked slot for the property visit has been cancelled successfully");
			}
			else
				throw new SlotNotFoundException("Slot details not found or Error occured due to invalid data");
	}

	@Override
	public List<SlotDetails> getAllSlots() {

		log.info("Inside getAllSlots Method to get all slots details");
		return slotRepository.findAll();
	}

	@Override
	public boolean deleteSlot(String slotId) {
		if(slotId != null) {
			slotRepository.deleteById(slotId);
			log.info("Slot deleted successfully");
			return true;
		}
		else
			return false;
	}

}
