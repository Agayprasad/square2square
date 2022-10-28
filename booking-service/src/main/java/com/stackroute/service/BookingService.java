package com.stackroute.service;
import com.stackroute.exception.PropertyException;
import com.stackroute.model.BookProperty;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    public void saveBooking(BookProperty bookProperty);
    Optional<BookProperty> bookProperty(String id, BookProperty bookProperty) throws PropertyException;
    //    BookProperty findBookProperty(String propertyId);
    Optional<BookProperty> findPropertyById(String id) throws PropertyException;
    //    List<BookProperty> findAll();
    void deleteBookPropertyById (String propertyId) throws PropertyException;

    List<BookProperty> findBookingByEmailId(String ownerEmailId);
    List<BookProperty> findBookPropertyByCustomer(String customerEmailId) throws PropertyException;
}
