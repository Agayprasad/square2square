package com.stackroute.repository;

import com.stackroute.model.Property;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PropertyServiceRepository extends MongoRepository<Property, String> {

 //@Query(value = "SELECT p FROM Property p WHERE p.Address.city = :city ");
 public List<Property> findAllByAddressCity(String city);

 Optional<Property> findByBuildingName(String s);
}
