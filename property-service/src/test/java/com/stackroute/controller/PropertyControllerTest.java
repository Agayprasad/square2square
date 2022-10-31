package com.stackroute.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.Exception.PropertyAlreadyExistsException;
import com.stackroute.Exception.PropertyNotFoundException;
import com.stackroute.model.Address;
import com.stackroute.model.Property;
import com.stackroute.service.PropertyServiceImpl;

import java.util.ArrayList;
import java.util.HashSet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {PropertyController.class})
@ExtendWith(SpringExtension.class)
class PropertyControllerTest {
    @Autowired
    private PropertyController propertyController;

    @MockBean
    private PropertyServiceImpl propertyServiceImpl;

    /**
     * Method under test: {@link PropertyController#addProperty(Property)}
     */
    @Test
    void testAddProperty() throws Exception {
        Address address = new Address();
        address.setCity("Oxford");
        address.setLocality("Locality");
        address.setPincode("Pincode");
        address.setPropertyNumber("42");
        address.setState("MD");

        Property property = new Property();
        property.setAddress(address);
        property.setArea(10.0d);
        property.setAreaDetails(Property.AreaDetails.square_ft);
        property.setBuildingName("Building Name");
        property.setEmailId("42");
        property.setLevel(1);
        property.setNumberOfRooms(1000);
        property.setPrice(10.0f);
        property.setPropertyId("42");
        property.setPropertyImages(new ArrayList<>());
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);
        when(propertyServiceImpl.addProperty((Property) any())).thenReturn(property);

        Address address1 = new Address();
        address1.setCity("Oxford");
        address1.setLocality("Locality");
        address1.setPincode("Pincode");
        address1.setPropertyNumber("42");
        address1.setState("MD");

        Property property1 = new Property();
        property1.setAddress(address1);
        property1.setArea(10.0d);
        property1.setAreaDetails(Property.AreaDetails.square_ft);
        property1.setBuildingName("Building Name");
        property1.setEmailId("42");
        property1.setLevel(1);
        property1.setNumberOfRooms(1000);
        property1.setPrice(10.0f);
        property1.setPropertyId("42");
        property1.setPropertyImages(new ArrayList<>());
        property1.setPropertyType(Property.PropertyType.plot);
        property1.setStatus(Property.Status.booked);
        String content = (new ObjectMapper()).writeValueAsString(property1);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v2/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"propertyId\":\"42\",\"emailId\":\"42\",\"buildingName\":\"Building Name\",\"price\":10.0,\"propertyType\":\"plot\","
                                        + "\"numberOfRooms\":1000,\"level\":1,\"areaDetails\":\"square_ft\",\"status\":\"booked\",\"area\":10.0,\"propertyImages"
                                        + "\":[],\"address\":{\"propertyNumber\":\"42\",\"city\":\"Oxford\",\"locality\":\"Locality\",\"state\":\"MD\",\"pincode\":"
                                        + "\"Pincode\"}}"));
    }

    /**
     * Method under test: {@link PropertyController#addProperty(Property)}
     */
    @Test
    void testAddProperty2() throws Exception {
        when(propertyServiceImpl.addProperty((Property) any()))
                .thenThrow(new PropertyAlreadyExistsException("An error occurred"));

        Address address = new Address();
        address.setCity("Oxford");
        address.setLocality("Locality");
        address.setPincode("Pincode");
        address.setPropertyNumber("42");
        address.setState("MD");

        Property property = new Property();
        property.setAddress(address);
        property.setArea(10.0d);
        property.setAreaDetails(Property.AreaDetails.square_ft);
        property.setBuildingName("Building Name");
        property.setEmailId("42");
        property.setLevel(1);
        property.setNumberOfRooms(1000);
        property.setPrice(10.0f);
        property.setPropertyId("42");
        property.setPropertyImages(new ArrayList<>());
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);
        String content = (new ObjectMapper()).writeValueAsString(property);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v2/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400))
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("An error occurred"));
    }

    /**
     * Method under test: {@link PropertyController#updateProperty(Property)}
     */
    @Test
    void testUpdateProperty() throws Exception {
        doNothing().when(propertyServiceImpl).updateProperty((Property) any());

        Address address = new Address();
        address.setCity("Oxford");
        address.setLocality("Locality");
        address.setPincode("Pincode");
        address.setPropertyNumber("42");
        address.setState("MD");

        Property property = new Property();
        property.setAddress(address);
        property.setArea(10.0d);
        property.setAreaDetails(Property.AreaDetails.square_ft);
        property.setBuildingName("Building Name");
        property.setEmailId("42");
        property.setLevel(1);
        property.setNumberOfRooms(1000);
        property.setPrice(10.0f);
        property.setPropertyId("42");
        property.setPropertyImages(new ArrayList<>());
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);
        String content = (new ObjectMapper()).writeValueAsString(property);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/api/v2/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"propertyId\":\"42\",\"emailId\":\"42\",\"buildingName\":\"Building Name\",\"price\":10.0,\"propertyType\":\"plot\","
                                        + "\"numberOfRooms\":1000,\"level\":1,\"areaDetails\":\"square_ft\",\"status\":\"booked\",\"area\":10.0,\"propertyImages"
                                        + "\":[],\"address\":{\"propertyNumber\":\"42\",\"city\":\"Oxford\",\"locality\":\"Locality\",\"state\":\"MD\",\"pincode\":"
                                        + "\"Pincode\"}}"));
    }

    /**
     * Method under test: {@link PropertyController#searchByLocation(String)}
     */
    @Test
    void testSearchByLocation() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.searchByLocation((String) any())).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/{location}", "Location");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link PropertyController#searchByLocation(String)}
     */
    @Test
    void testSearchByLocation2() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.searchByLocation((String) any()))
                .thenThrow(new PropertyNotFoundException("An error occurred"));
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/{location}", "Location");
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400))
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("An error occurred"));
    }

    /**
     * Method under test: {@link PropertyController#searchByLocation(String)}
     */
  /**  @Test
    void testSearchByLocation3() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.searchByLocation((String) any())).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v2/{location}", "Location");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link PropertyController#deleteProperty()}
     */
    @Test
    void testDeleteProperty() throws Exception {
        doNothing().when(propertyServiceImpl).deleteAllData();
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/api/v2/delete");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    /**
     * Method under test: {@link PropertyController#deleteProperty()}
     */
    @Test
    void testDeleteProperty2() throws Exception {
        doNothing().when(propertyServiceImpl).deleteAllData();
        MockHttpServletRequestBuilder deleteResult = MockMvcRequestBuilders.delete("/api/v2/delete");
        deleteResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(deleteResult)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    /**
     * Method under test: {@link PropertyController#deletePropertyById(String)}
     */
    @Test
    void testDeletePropertyById() throws PropertyNotFoundException, Exception {
        doNothing().when(propertyServiceImpl).deleteById((String) any());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/api/v2/deletebyid/{id}", "42");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    /**
     * Method under test: {@link PropertyController#deletePropertyById(String)}
     */
    @Test
    void testDeletePropertyById2() throws PropertyNotFoundException, Exception {
        doThrow(new PropertyNotFoundException("An error occurred")).when(propertyServiceImpl).deleteById((String) any());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/api/v2/deletebyid/{id}", "42");
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400))
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("An error occurred"));
    }

    /**
     * Method under test: {@link PropertyController#deletePropertyById(String)}
     */
   /** @Test
    void testDeletePropertyById3() throws PropertyNotFoundException, Exception {
        doNothing().when(propertyServiceImpl).deleteById((String) any());
        MockHttpServletRequestBuilder deleteResult = MockMvcRequestBuilders.delete("/api/v2/deletebyid/{id}", "42");
        deleteResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(deleteResult)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    /**
     * Method under test: {@link PropertyController#getAllPropertyDetails()}
     */
    @Test
    void testGetAllPropertyDetails() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.findAllPropertDetails()).thenReturn(new HashSet<>());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/findAll");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link PropertyController#getAllPropertyDetails()}
     */
    @Test
    void testGetAllPropertyDetails2() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.findAllPropertDetails()).thenThrow(new PropertyNotFoundException("An error occurred"));
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/findAll");
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400))
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("An error occurred"));
    }

    /**
     * Method under test: {@link PropertyController#getAllPropertyDetails()}
     */
  /**  @Test
    void testGetAllPropertyDetails3() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.findAllPropertDetails()).thenReturn(new HashSet<>());
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v2/findAll");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    /**
     * Method under test: {@link PropertyController#getPropertyDetailById(String)}
     */
    @Test
    void testGetPropertyDetailById() throws PropertyNotFoundException, Exception {
        Address address = new Address();
        address.setCity("Oxford");
        address.setLocality("Locality");
        address.setPincode("Pincode");
        address.setPropertyNumber("42");
        address.setState("MD");

        Property property = new Property();
        property.setAddress(address);
        property.setArea(10.0d);
        property.setAreaDetails(Property.AreaDetails.square_ft);
        property.setBuildingName("Building Name");
        property.setEmailId("42");
        property.setLevel(1);
        property.setNumberOfRooms(1000);
        property.setPrice(10.0f);
        property.setPropertyId("42");
        property.setPropertyImages(new ArrayList<>());
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);
        when(propertyServiceImpl.findPropertyById((String) any())).thenReturn(property);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/findbyid/{id}", "42");
        MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"propertyId\":\"42\",\"emailId\":\"42\",\"buildingName\":\"Building Name\",\"price\":10.0,\"propertyType\":\"plot\","
                                        + "\"numberOfRooms\":1000,\"level\":1,\"areaDetails\":\"square_ft\",\"status\":\"booked\",\"area\":10.0,\"propertyImages"
                                        + "\":[],\"address\":{\"propertyNumber\":\"42\",\"city\":\"Oxford\",\"locality\":\"Locality\",\"state\":\"MD\",\"pincode\":"
                                        + "\"Pincode\"}}"));
    }

    /**
     * Method under test: {@link PropertyController#getPropertyDetailById(String)}
     */
    @Test
    void testGetPropertyDetailById2() throws PropertyNotFoundException, Exception {
        when(propertyServiceImpl.findPropertyById((String) any()))
                .thenThrow(new PropertyNotFoundException("An error occurred"));
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v2/findbyid/{id}", "42");
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(propertyController)
                .build()
                .perform(requestBuilder);
        actualPerformResult.andExpect(MockMvcResultMatchers.status().isNoContent())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("An error occurred"));
    }
}

