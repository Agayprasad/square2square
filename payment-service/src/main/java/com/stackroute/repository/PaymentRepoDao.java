package com.stackroute.repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.mongodb.repository.MongoRepository;

import com.stackroute.model.Payment;

public interface PaymentRepoDao extends JpaRepository<Payment,Integer>{

}