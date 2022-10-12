package com.stackroute.service;

import com.stackroute.Exception.PropertyAlreadyExistsException;
import com.stackroute.Exception.PropertyNotFoundException;
import com.stackroute.model.Property;

import java.util.HashSet;
import java.util.List;

public interface PropertyService {
    public Property addProperty(Property p) throws PropertyAlreadyExistsException;

  public  HashSet<Property> findAllPropertDetails() throws PropertyNotFoundException;

    public Property findPropertyById(String id) throws PropertyNotFoundException;

   public void deleteAllData();

   public void deleteById(String id) throws PropertyNotFoundException;

   public void updateProperty(Property property);

    public List<Property> searchByLocation(String location) throws PropertyNotFoundException;
}
