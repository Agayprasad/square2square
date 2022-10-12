package com.stackroute.repository;

import com.stackroute.model.BookProperty;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookingRepo extends MongoRepository<BookProperty,String> {
//    Optional<BookProperty> findAllById(String ownerEmailId);
//    BookProperty findBookProperty(String propertyId);
//    BookProperty findByEmail (String ownerEmailId);
//    BookProperty findByEmail (String customerEmailId);
}
