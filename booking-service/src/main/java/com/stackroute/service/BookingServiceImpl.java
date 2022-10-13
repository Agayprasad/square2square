package com.stackroute.service;

import com.stackroute.model.Status;
import com.stackroute.repository.BookingRepo;
import com.stackroute.model.BookProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.MongoOperations;
//import com.stackroute.model.Status;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo repo;

    @Autowired
    private MongoOperations mongoOperation;

    @Override
    public Optional<BookProperty> bookProperty(String id, BookProperty bookProperty) {
        Query query = new Query();
        BookProperty book = mongoOperation
                .findOne(query.addCriteria(Criteria.where("_id")
                .is(id)),BookProperty.class);
        if (bookProperty.getAmountPaid()< book.getPropertyValue()){
            book.setCustomerEmailId(bookProperty.getCustomerEmailId());
            book.setAmountPaid(bookProperty.getAmountPaid());
            book.setStatus(Status.Booked);
            mongoOperation.save(book);
        }
        else if (bookProperty.getAmountPaid() == book.getPropertyValue()){
            book.setCustomerEmailId(bookProperty.getCustomerEmailId());
            book.setAmountPaid(bookProperty.getAmountPaid());
            book.setStatus(Status.Paid);
            mongoOperation.save(book);
        }
        return repo.findById(id);
    }
//
//    @Override
//    public BookProperty findBookProperty(String propertyId) {
////        return BookingRepo.findBookProperty(propertyId);
//        return  null;
//    }
//
    @Override
    public Optional<BookProperty> findPropertyById(String id) {

        return repo.findById(id);
    }

    @Override
    public void deleteBookPropertyById(String propertyId) {
        Query query = new Query();
        BookProperty book = mongoOperation
                .findOne(query.addCriteria(Criteria.where("_id")
                        .is(propertyId)),BookProperty.class);
        book.setStatus(Status.Canceled);
        book.setAmountPaid(0.0);
        mongoOperation.save(book);
    }

    @Override
    public Optional<BookProperty> findBookingByEmailId(String ownerEmailId) {
        Query query = new Query();
        BookProperty book = mongoOperation
                .findOne(query.addCriteria(Criteria.where("ownerEmailId")
                        .is(ownerEmailId)),BookProperty.class);
        return Optional.ofNullable(book);
    }
//
//    @Override
//    public List<BookProperty> findAll() {
//        return null;
//    }
//
//    @Override
//    public void deleteBookPropertyById(String propertyId) {
//
//    }
}
