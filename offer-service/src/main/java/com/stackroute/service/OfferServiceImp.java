package com.stackroute.service;


import com.stackroute.model.Offer;
import com.stackroute.repository.OfferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
public class OfferServiceImp  implements OfferService {

    OfferRepository offerRepository;

    @Autowired
    public OfferServiceImp(OfferRepository offerRepository) {
        this.offerRepository = offerRepository;
    }

    @Override
    public void addOffer(Offer offer) {
        offerRepository.save(offer);
    }

    @Override
    public List<Offer> findAllOffers() {

        return offerRepository.findAll();
    }

    @Override
    public Offer findOfferByID(String id) {
        return offerRepository.findById(id).get();
    }

    @Override
    public void deleteOffer(String id) {
        offerRepository.deleteById(id);


    }

    @Override
    public void updatsOffer(Offer offer) { offerRepository.save(offer);

    }
}

