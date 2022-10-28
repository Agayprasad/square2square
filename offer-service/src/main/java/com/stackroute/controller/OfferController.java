package com.stackroute.controller;




import com.stackroute.model.Offer;
import com.stackroute.service.OfferServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/api/v3")
public class OfferController {


    @Autowired
    OfferServiceImp offerServiceImp;

    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application Offer Service ";
    }

    @PostMapping("/addOffer")
    public void addOffer(@RequestBody Offer offer) {
        offerServiceImp.addOffer(offer);
    }

    @GetMapping("/findAll")
    public List<Offer> getAllBook() {
        return offerServiceImp.findAllOffers();
    }

    @GetMapping("/findbyid/{id}")
    public Offer getOfferById(@PathVariable String id) {
        return offerServiceImp.findOfferByID(id);
    }

    @DeleteMapping("/deleteOfferById/{id}")
    public void deleteoffer(@PathVariable String id) {
        offerServiceImp.deleteOffer(id);
    }


    @PutMapping("/update/")
    public void updateoffers(@RequestBody Offer offer)
            { offerServiceImp.updatsOffer(offer);

    }

}


