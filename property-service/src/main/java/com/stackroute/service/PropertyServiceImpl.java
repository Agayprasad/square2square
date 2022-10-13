package com.stackroute.service;

import com.stackroute.Exception.PropertyNotFoundException;
import com.stackroute.Exception.PropertyAlreadyExistsException;
import com.stackroute.model.Property;
import com.stackroute.repository.PropertyServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Autowired
    PropertyServiceRepository propertyrepo;


    @Override
    public Property addProperty(Property p) throws PropertyAlreadyExistsException {
        Optional<Property> optionalProperty = propertyrepo.findByBuildingName(p.getBuildingName());
        if (optionalProperty.isPresent()) {
            throw new PropertyAlreadyExistsException("Property already Exists");
        } else {
            return propertyrepo.save(p);
        }
    }


    @Override
    public HashSet<Property> findAllPropertDetails() throws PropertyNotFoundException {
        HashSet<Property> propertylist = new HashSet<>();

        propertyrepo.findAll().forEach(properties -> propertylist.add(properties));
        if (propertylist.isEmpty())
            throw new PropertyNotFoundException();
        // return empList;
        return propertylist;

    }


    @Override
    public Property findPropertyById(String id) throws PropertyNotFoundException {

        Optional<Property> propertyOptional = propertyrepo.findById(id);
        if (propertyOptional.isPresent())
            return propertyOptional.get();
        else
            throw new PropertyNotFoundException("Property you are looking for is not present");


        //else
        //return null;
    }

    @Override
    public void deleteAllData() {

        propertyrepo.deleteAll();


    }

    @Override
    public void deleteById(String id) throws PropertyNotFoundException {
        Optional<Property> optionalProperty = propertyrepo.findById(id);
        if (optionalProperty.isPresent()) {
            propertyrepo.deleteById(id);
        } else {
            throw new PropertyNotFoundException("Invalid property");
        }


    }


    @Override
    public void updateProperty(Property property) {
        propertyrepo.save(property);

    }


    @Override
    public List<Property> searchByLocation(String location) throws PropertyNotFoundException {
        List<Property> propertyList = propertyrepo.findAllByAddressCity(location);
        if (propertyList.isEmpty()) {
            throw new PropertyNotFoundException("No properties found in given location");
        } else {
            return propertyList;
        }

    }
}
