package com.stackroute.controller;

import com.stackroute.exception.PropertyException;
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
    public ResponseEntity<Optional<BookProperty>> allProperties(@PathVariable String id) throws PropertyException {
        return new ResponseEntity(reposervice.findPropertyById(id),HttpStatus.OK);
    }




    @PatchMapping("/BookProperty/{id}")
    public ResponseEntity<Optional<BookProperty>> bookProperty(@PathVariable @NotNull String id,
                                                               @RequestBody BookProperty bookProperty) throws PropertyException {
        return new ResponseEntity(reposervice.bookProperty(id, bookProperty),HttpStatus.OK);
    }


    @DeleteMapping("/deleteBooking/{pid}")
    public ResponseEntity<String> deleteBooking(@PathVariable String pid) throws PropertyException {
        reposervice.deleteBookPropertyById(pid);
        return new ResponseEntity("Cancelled Successfully", HttpStatus.OK);

    }


    @GetMapping("/findBookingsByOwnerEmailId/{ownerEmailId}")
    public ResponseEntity<Optional<BookProperty>> allBookedProperties(@PathVariable String ownerEmailId){
        return new ResponseEntity(reposervice.findBookingByEmailId(ownerEmailId),HttpStatus.OK);
    }

    @GetMapping("/findBookingsByCustomerEmailId/{customerEmailId}")
    public ResponseEntity<Optional<BookProperty>> allBookedPropertiesCustomer(@PathVariable String customerEmailId) throws PropertyException {
        return new ResponseEntity(reposervice.findBookPropertyByCustomer(customerEmailId),HttpStatus.OK);
    }

<<<<<<< HEAD

=======
//    @DeleteMapping("/deleteBooking/{pid}")
//    public ResponseEntity<String> deleteBooking(@PathVariable String pid){
////        repo.deleteById(pid);
//        return new ResponseEntity("Deleted Successfully", HttpStatus.OK);
//    }

    @PostMapping("/save")
    public void saveBooking(@RequestBody BookProperty bookProperty) {
        reposervice.saveBooking(bookProperty);
    }
>>>>>>> 1418148b73d28467f187860b0b9dbfd6258fe1c9
}
