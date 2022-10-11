package com.stackroute.repository;

import com.stackroute.model.Offer;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.yaml.snakeyaml.events.Event;



    public interface OfferRepository extends MongoRepository<Offer,String> {

    }

