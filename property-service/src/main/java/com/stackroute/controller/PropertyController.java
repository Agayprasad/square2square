package com.stackroute.controller;

import com.stackroute.Exception.PropertyAlreadyExistsException;
import com.stackroute.Exception.PropertyNotFoundException;
import com.stackroute.model.Property;
import com.stackroute.service.PropertyServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@CrossOrigin
@RequestMapping("/api/v2")
public class PropertyController {
    @Autowired
    PropertyServiceImpl propertyservice;

    /*
    HTTP METHOD-POST
    API ENDPOINT- api/v2/add
    Request Body
    Response code-200 OK,400 BadRequest
     */

    @GetMapping("/")
    public String welcome(){

        return "Welcome to Square 2 Square Application property Service ";
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProperty(@RequestBody Property property) {
        try {
            Property foundProperty = propertyservice.addProperty(property);
            return new ResponseEntity<>(foundProperty, HttpStatus.OK);
        } catch (PropertyAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    /*
    HTTP METHOD-GET
    API ENDPOINT- api/v2/findAll
    Response code-200 OK,400 BadRequest
     */

    @GetMapping("/findAll")
    public ResponseEntity<?> getAllPropertyDetails() {

        //return propertyservice.findAllPropertDetails();

        Set<Property> listOfAll = null;
        try {
            listOfAll = propertyservice.findAllPropertDetails();
        } catch (PropertyNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<HashSet<Property>>((HashSet<Property>) listOfAll, HttpStatus.OK);
    }

     /*
    HTTP METHOD-GET
    API ENDPOINT- api/v2/findbyid
    Path Variable
    Response code-200 OK,400 BadRequest,204 NoContent
     */

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<?> getPropertyDetailById(@PathVariable String id) {
        try {
            Property propertyById = propertyservice.findPropertyById(id);
            if (propertyById != null)
                return new ResponseEntity<>(propertyById, HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch (PropertyNotFoundException e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NO_CONTENT);
        }
        catch (Exception e) {
            return new ResponseEntity<>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
     /*
    HTTP METHOD-DELETE
    API ENDPOINT- api/v2/delete
    Response code-200 OK,400 BadRequest
     */

    @DeleteMapping("/delete")
    public void deleteProperty() {
        propertyservice.deleteAllData();

    }
     /*
    HTTP METHOD-DELETE
    API ENDPOINT- api/v2/deletebyid
    Path Variable
    Response code-200 OK,400 BadRequest
     */

    @DeleteMapping("/deletebyid/{id}")
    public ResponseEntity<?> deletePropertyById(@PathVariable String id) {
        try {
            propertyservice.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (PropertyNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    /*
   HTTP METHOD-PUT
   API ENDPOINT- api/v2/update
   Request Body
   Response code-200 OK,400 BadRequest
    */
    @PutMapping("/update")
    public ResponseEntity<?> updateProperty(@RequestBody Property property) {

        propertyservice.updateProperty(property);
        return new ResponseEntity<>(property, HttpStatus.OK);

    }

     /*
    HTTP METHOD-GET
    API ENDPOINT- api/v2/location
    Path Variable
    Response code-200 OK,400 BadRequest
     */

    @GetMapping("/{location}")
    public ResponseEntity<?> searchByLocation(@PathVariable String location) {

        try {
          List<Property> propertyList=  propertyservice.searchByLocation(location);
          return new ResponseEntity<>(propertyList,HttpStatus.OK);
        } catch (PropertyNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
