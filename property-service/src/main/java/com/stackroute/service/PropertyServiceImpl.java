package com.stackroute.service;

import com.stackroute.Exception.BusinessException;
import com.stackroute.model.Property;
import com.stackroute.repository.PropertyServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService{

    @Autowired
    PropertyServiceRepository propertyrepo;

    HashSet<Property>propertylist=new HashSet<>();


    @Override
    public Property addProperty(Property p) {
    try {
        if (p.getEmailId().isEmpty() || p.getEmailId().length() == 0) {
            throw new BusinessException("601", "Please send proper email id It is blank");

        }
            return propertyrepo.save(p);

    }catch (IllegalArgumentException e) {
        throw new BusinessException("602","given email id is null" + e.getMessage());
    }catch (Exception e) {
        throw new BusinessException("603","Something went wrong in Service layer while saving the Property" + e.getMessage());//for generalised error
    }


    }

    @Override
    public HashSet<Property> findAllPropertDetails() {
        try {
            propertyrepo.findAll().forEach(properties -> propertylist.add(properties));
            if (propertylist.isEmpty())
                throw new BusinessException("604", "Hey list completely empty, we have nothing to return");
            // return empList;
            return propertylist;

        } catch (Exception e) {
            throw new BusinessException("605", "Something went wrong in Service layer while fetching all employees" + e.getMessage());
        }
    }



    @Override
    public Property findPropertyById(String id) {
        try {
            Optional<Property> propertyOptional = propertyrepo.findById(id);
            if (propertyOptional.isPresent())
                return propertyOptional.get();
            else
               return null;

        } catch (IllegalArgumentException e) {
                throw new BusinessException("606","given property id is null, please send some id to be searched" + e.getMessage());
            }
		catch (java.util.NoSuchElementException e) {
                throw new BusinessException("607","given property id doesnot exist in DB" + e.getMessage());
            }catch (Exception e) {
                throw new BusinessException("608","Something went wrong in Service layer while fetching all employees" + e.getMessage());
            }

         //else
           //return null;
    }

    @Override
    public void deleteAllData() {
        try {

            propertyrepo.deleteAll();
        }catch(Exception e) {
            throw new BusinessException("609","Something went wrong in Service layer while fetching all employees" + e.getMessage());
        }


    }

    @Override
    public void deleteById(String id) {
        try {
            propertyrepo.deleteById(id);

        }catch (IllegalArgumentException e) {
            throw new BusinessException("610","given property id is null, please send some id to be deleted" + e.getMessage());

       }catch (java.util.NoSuchElementException e) {
            throw new BusinessException("611", "given property id doesnot exist in DB" + e.getMessage());
        }catch (Exception e) {
           throw new BusinessException("612","Something went wrong in Service layer while fetching all employees" + e.getMessage());


        }

    }



    @Override
    public void updateProperty(Property property) {
        try {
              propertyrepo.save(property);

        }catch (IllegalArgumentException e) {
            throw new BusinessException("613","given property details doesn't exist, please send some valid details to be updated" + e.getMessage());
        }catch (Exception e) {
            throw new BusinessException("614","Something went wrong in Service layer while fetching all employees" + e.getMessage());
        }

    }



   @Override
   public Property searchByLocation(String location) {
       propertyrepo.findAllByAddressCity(location);
        return null;

    }
}
