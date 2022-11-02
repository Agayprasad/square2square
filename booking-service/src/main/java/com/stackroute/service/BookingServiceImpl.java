package com.stackroute.service;

import com.stackroute.config.BookingPublisher;
import com.stackroute.exception.PropertyException;
import com.stackroute.model.Status;
import com.stackroute.repository.BookingRepo;
import com.stackroute.model.BookProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.MongoOperations;
//import com.stackroute.model.Status;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo repo;

    @Autowired
    private MongoOperations mongoOperation;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private BookingPublisher bookingPublisher;

    @Override
    public BookProperty bookProperty(String id, BookProperty bookProperty) throws PropertyException {

        //Query query = new Query();
       // BookProperty book = repo.findById(id).get();
        /*
        if (book != null) {
            if (bookProperty.getAmountPaid() <book.getPropertyValue()) {
               // book.setCustomerEmailId(bookProperty.getCustomerEmailId());
               // book.setAmountPaid(bookProperty.getAmountPaid());
                bookProperty.setStatus(Status.Booked);
                mongoOperation.save(book);
                bookingPublisher.sendMessageToRabbitMq(book);
                log.info("Sending message to rabbitmq after booking...");
            } else if (bookProperty.getAmountPaid() == book.getPropertyValue()) {
               // book.setCustomerEmailId(bookProperty.getCustomerEmailId());
               // book.setAmountPaid(bookProperty.getAmountPaid());
                bookProperty.setStatus(Status.Paid);
                mongoOperation.save(book);
                bookingPublisher.sendMessageToRabbitMq(book);
                log.info("Sending property booking details to rabbitmq after paying...");
            }

        }else {
            //throw new PropertyException("Property not found");
            repo.save(bookProperty);
        }

         */
        bookingPublisher.sendMessageToRabbitMq(bookProperty);
        log.info("Sending message to rabbitmq after booking...");
        return repo.save(bookProperty);

       // return repo.findById(id);
    }
    //
//    @Override
//    public BookProperty findBookProperty(String propertyId) {
////        return BookingRepo.findBookProperty(propertyId);
//        return  null;
//    }
//
    @Override
    public Optional<BookProperty> findPropertyById(String id) throws PropertyException {

        Optional<BookProperty> book = repo.findById(id);
        if (book.isPresent()){
            return book;
        }else {
            throw new PropertyException("Property No Found");
        }
    }

    @Override
    public void deleteBookPropertyById(String propertyId) throws PropertyException {
        Query query = new Query();
        BookProperty book = mongoOperation
                .findOne(query.addCriteria(Criteria.where("_id")
                        .is(propertyId)),BookProperty.class);
        if (book!=null) {
            book.setStatus(Status.Canceled);
            book.setAmountPaid(0.0);
            mongoOperation.save(book);
        }
        else {
            throw new PropertyException("Property Does not exist");
        }
    }

    @Override
    public List<BookProperty> findBookingByEmailId(String ownerEmailId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("ownerEmailId").is(ownerEmailId));
        List<BookProperty> ownerproperties = mongoTemplate.find(query, BookProperty.class);;

        return ownerproperties;
    }

    @Override
    public List<BookProperty> findBookPropertyByCustomer(String customerEmailId) throws PropertyException {
        Query query = new Query();
        query.addCriteria(Criteria.where("customerEmailId").is(customerEmailId));
        List<BookProperty> customerproperties = mongoTemplate.find(query, BookProperty.class);
        if (!customerproperties.isEmpty()){
            return customerproperties;
        }else {
            throw new PropertyException("Enter a valid owner mail id");
        }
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

    public void saveBooking(BookProperty bookProperty) {
        repo.save(bookProperty);
    }
}
