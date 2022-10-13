package com.stackroute.repository;

import com.stackroute.model.CardDetails;
import com.stackroute.model.OrderRequestModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardDetailsRepoDao extends JpaRepository<CardDetails,String> {
}
