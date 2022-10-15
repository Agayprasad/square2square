package com.stackroute.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stackroute.model.OrderRequestModel;

public interface OrderRepoDao extends JpaRepository<OrderRequestModel,String>{

}