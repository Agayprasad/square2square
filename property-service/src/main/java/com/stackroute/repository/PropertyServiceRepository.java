package com.stackroute.repository;

import com.stackroute.model.Property;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PropertyServiceRepository extends MongoRepository<Property, String> {
 public List<Property> findAllByAddressCity(String city);
}
