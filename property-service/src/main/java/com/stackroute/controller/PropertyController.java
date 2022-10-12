package com.stackroute.controller;

import com.stackroute.Exception.BusinessException;
import com.stackroute.Exception.ControllerException;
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
@RequestMapping("/api/v2")
public class PropertyController {
@Autowired
    PropertyServiceImpl propertyservice;

@PostMapping ("/add")
    public ResponseEntity<?> addProperty(@RequestBody Property property){
   try {
       Property foundProperty = propertyservice.addProperty(property);
       return new ResponseEntity<>(foundProperty, HttpStatus.OK);
   }catch (BusinessException e) {
       ControllerException ce = new ControllerException(e.getErrorCode(),e.getErrorMessage());
       return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
   }catch (Exception e) {
       ControllerException ce = new ControllerException("615","Something went wrong in controller");
       return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
   }


}
    @GetMapping("/findAll")
    public ResponseEntity<HashSet<Property>>getAllPropertyDetails(){

    //return propertyservice.findAllPropertDetails();

     Set<Property> listOfAll= propertyservice.findAllPropertDetails();
     return new ResponseEntity<HashSet<Property>>((HashSet<Property>) listOfAll,HttpStatus.OK);
    }

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<?> getPropertyDetailById(@PathVariable String id){
    try {
        Property propertyById = propertyservice.findPropertyById(id);
        if (propertyById != null)
            return new ResponseEntity<>(propertyById, HttpStatus.OK);
        else
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch(BusinessException e) {
        ControllerException ce = new ControllerException(e.getErrorCode(),e.getErrorMessage());
        return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
    }catch (Exception e) {
        ControllerException ce = new ControllerException("616","Something went wrong in controller");
        return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
    }
    }

      @DeleteMapping("/delete")
      public void deleteProperty(){
        propertyservice.deleteAllData();

    }

      @DeleteMapping("/deletebyid/{id}")
     public ResponseEntity<?> deletePropertyById(@PathVariable String id){
    try{
          propertyservice.deleteById(id);
          return new ResponseEntity<>(HttpStatus.OK);
          }catch(Exception e){
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

      }

      @PutMapping("/update")
    public ResponseEntity<?> updateProperty(@RequestBody Property property){

          propertyservice.updateProperty(property)
;       return new ResponseEntity<>(property,HttpStatus.OK);

      }

      @GetMapping("/location")
      public List<Property> searchByLocation(@PathVariable String location){

          propertyservice.searchByLocation(location);
          return null;
     }

}
