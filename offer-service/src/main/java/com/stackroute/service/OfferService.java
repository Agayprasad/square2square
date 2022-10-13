package com.stackroute.service;

import com.stackroute.model.Offer;

import java.util.HashSet;
import java.util.List;

public interface OfferService {

    public void addOffer(Offer offer);
    List<Offer> findAllOffers();
    Offer findOfferByID(String id);
    public void deleteOffer(String id);

    public void updatsOffer(Offer offer);

}



