package com.stackroute.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.stackroute.exception.InvalidSlotDetailsException;
import com.stackroute.exception.SlotNotFoundException;
import com.stackroute.model.SlotDetails;
import com.stackroute.service.SlotServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v4")
public class SlotController {

    private final SlotServiceImpl slotServiceImpl;

    /*
     *This API is used for creating new Slot
     */
    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application slot Service ";
    }
    @PostMapping("/")
    public ResponseEntity<String> createSlot(@RequestBody SlotDetails slotDetails) throws JsonProcessingException, InvalidSlotDetailsException {
       try {
           slotServiceImpl.createSlot(slotDetails);
           log.info("Successfully created slot for the property visit");
           return new ResponseEntity<String>("Slot Created Successfully", HttpStatus.OK);
       }
       catch (InvalidSlotDetailsException e) {
           log.info(e.getMessage());
           return new ResponseEntity<String>("Error Occured during slot creation", HttpStatus.BAD_REQUEST);
       }

    }

    /*
     *This API is used for booking a slot to visit the property
     */
    @PutMapping("/{slotId}/{customerEmailId}")
    public ResponseEntity<String> bookSlot(@PathVariable String slotId, @PathVariable String customerEmailId) throws SlotNotFoundException {
        try {
            slotServiceImpl.bookSlot(slotId, customerEmailId);
            log.info("Successfully booked slot for the property visit");
            return new ResponseEntity<String>("Slot Booked Successfully", HttpStatus.OK);
        }
        catch(SlotNotFoundException e) {
            log.info(e.getMessage());
            return new ResponseEntity<String>("Error occured during slot booking", HttpStatus.BAD_REQUEST);
        }
    }

    /*
     *This API is to view all the available slots to visit for the given property
     */
    @GetMapping("/availableSlots/{propertyId}")
    public ResponseEntity<List<SlotDetails>> getAllAvailableSlots(@PathVariable String propertyId) {

        List<SlotDetails> bookedSlots = slotServiceImpl.getAllAvailableSlot(propertyId);
        return new ResponseEntity<List<SlotDetails>>(bookedSlots, HttpStatus.OK);
    }

    /*
     *This API is to view the booked slot to visit the property
     */
    @GetMapping("/bookedSlots/{customerEmailId}")
    public ResponseEntity<List<SlotDetails>> getAllBookedSlotsByCustomer(@PathVariable String customerEmailId) {

        List<SlotDetails> slotDetails =  slotServiceImpl.getAllBookedSlotsByCustomer(customerEmailId);
        return new ResponseEntity<List<SlotDetails>>(slotDetails, HttpStatus.OK);
    }

    /*
     *Property Owner can view all the booked slots for their property
     */
    @GetMapping("/{propertyId}")
    public ResponseEntity<List<SlotDetails>> getAllBookedSlotsForProperty(@PathVariable String propertyId) {
        List<SlotDetails> slotDetails =  slotServiceImpl.getAllBookedSlotsForProperty(propertyId);
        return new ResponseEntity<List<SlotDetails>>(slotDetails, HttpStatus.OK);
    }

    /*
     *This API is used for cancelling the booked slot to visit the property
     */
    @PutMapping("/cancel/{slotId}")
    public ResponseEntity<String> cancelBookedSlot(@PathVariable String slotId) throws SlotNotFoundException {
        try {
            slotServiceImpl.cancelBookedSlot(slotId);
            log.info("Successfully cancelled the booked slot for the property visit");
            return new ResponseEntity<String>("Cancelled booked slot", HttpStatus.OK);
        }
        catch(SlotNotFoundException e) {
            log.info(e.getMessage());
            return new ResponseEntity<String>("Unable to cancel the booked slot", HttpStatus.BAD_REQUEST);
        }
    }

    /*
    *This API is use to delete the unwanted slots
     */
    @DeleteMapping("/{SlotId}")
    public ResponseEntity<HttpStatus> deleteSlot(@PathVariable String SlotId) {

        if(slotServiceImpl.deleteSlot(SlotId))
            return new ResponseEntity("Slot Deleted", HttpStatus.OK);
        else
            return new ResponseEntity("Slot Not Found", HttpStatus.BAD_REQUEST);
    }

}
