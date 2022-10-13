package com.stackroute.controller;

import com.stackroute.model.BookProperty;
import com.stackroute.repository.BookingRepo;
import com.stackroute.service.BookingService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v6")
public class PropertyBookingController {

    @Autowired
    private BookingService reposervice;

//    BookProperty bookProperties = new BookProperty() ;

    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application Booking Service ";
    }

    @Autowired
    private BookingRepo repo;

    @GetMapping("/findPropertiesById/{id}")
    public ResponseEntity<Optional<BookProperty>> allProperties(@PathVariable String id){
        return new ResponseEntity(reposervice.findPropertyById(id),HttpStatus.OK);
    }




    @PutMapping("/BookProperty/{id}")
    public ResponseEntity<Optional<BookProperty>> bookProperty(@PathVariable @NotNull String id,
                                               @RequestBody BookProperty bookProperty){
        return new ResponseEntity(reposervice.bookProperty(id, bookProperty),HttpStatus.OK);
    }


    @DeleteMapping("/deleteBooking/{pid}")
    public ResponseEntity<String> deleteBooking(@PathVariable String pid){
        reposervice.deleteBookPropertyById(pid);
        return new ResponseEntity("Cancelled Successfully", HttpStatus.OK);

    }


    @GetMapping("/findBookingsByOwnerEmailId/{ownerEmailId}")
    public ResponseEntity<Optional<BookProperty>> allBookedProperties(@PathVariable String ownerEmailId){
        return new ResponseEntity(reposervice.findBookingByEmailId(ownerEmailId),HttpStatus.OK);
    }

//    @DeleteMapping("/deleteBooking/{pid}")
//    public ResponseEntity<String> deleteBooking(@PathVariable String pid){
////        repo.deleteById(pid);
//        return new ResponseEntity("Deleted Successfully", HttpStatus.OK);
//
//    }


}
