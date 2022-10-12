package com.stackroute.service;

import com.stackroute.model.Property;

import java.util.HashSet;

public interface PropertyService {
    public Property addProperty(Property p);

  public  HashSet<Property> findAllPropertDetails();

    public Property findPropertyById(String id);

   public void deleteAllData();

   public void deleteById(String id);

   public void updateProperty(Property property);

    public Property searchByLocation(String location);
}
