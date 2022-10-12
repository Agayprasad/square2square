package com.stackroute.service;
import com.stackroute.model.BookProperty;

import java.util.Optional;

public interface BookingService {

    Optional<BookProperty> bookProperty(String id, BookProperty bookProperty);
//    BookProperty findBookProperty(String propertyId);
    Optional<BookProperty> findPropertyById(String id);
//    List<BookProperty> findAll();
    void deleteBookPropertyById (String propertyId);

    Optional<BookProperty> findBookingByEmailId(String ownerEmailId);
}
