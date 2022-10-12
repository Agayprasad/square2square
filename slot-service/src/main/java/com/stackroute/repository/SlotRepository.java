package com.stackroute.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.stackroute.model.SlotDetails;

public interface SlotRepository extends MongoRepository<SlotDetails, String>{

}
