package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.stackroute.Exception.PropertyAlreadyExistsException;
import com.stackroute.Exception.PropertyNotFoundException;
import com.stackroute.model.Address;
import com.stackroute.model.Property;
import com.stackroute.repository.PropertyServiceRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {PropertyServiceImpl.class})
@ExtendWith(SpringExtension.class)
class PropertyServiceImplTest {
    @Autowired
    private PropertyServiceImpl propertyServiceImpl;

    @MockBean
    private PropertyServiceRepository propertyServiceRepository;

    /**
     * Method under test: {@link PropertyServiceImpl#addProperty(Property)}
     */
    @Test
    void testAddProperty() throws PropertyAlreadyExistsException {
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
        Optional<Property> ofResult = Optional.of(property1);
        when(propertyServiceRepository.save((Property) any())).thenReturn(property);
        when(propertyServiceRepository.findByBuildingName((String) any())).thenReturn(ofResult);

        Address address2 = new Address();
        address2.setCity("Oxford");
        address2.setLocality("Locality");
        address2.setPincode("Pincode");
        address2.setPropertyNumber("42");
        address2.setState("MD");

        Property property2 = new Property();
        property2.setAddress(address2);
        property2.setArea(10.0d);
        property2.setAreaDetails(Property.AreaDetails.square_ft);
        property2.setBuildingName("Building Name");
        property2.setEmailId("42");
        property2.setLevel(1);
        property2.setNumberOfRooms(1000);
        property2.setPrice(10.0f);
        property2.setPropertyId("42");
        property2.setPropertyImages(new ArrayList<>());
        property2.setPropertyType(Property.PropertyType.plot);
        property2.setStatus(Property.Status.booked);
        assertThrows(PropertyAlreadyExistsException.class, () -> propertyServiceImpl.addProperty(property2));
        verify(propertyServiceRepository).findByBuildingName((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#addProperty(Property)}
     */
    @Test
    void testAddProperty2() throws PropertyAlreadyExistsException {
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
        when(propertyServiceRepository.save((Property) any())).thenReturn(property);
        when(propertyServiceRepository.findByBuildingName((String) any())).thenReturn(Optional.empty());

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
        assertSame(property, propertyServiceImpl.addProperty(property1));
        verify(propertyServiceRepository).save((Property) any());
        verify(propertyServiceRepository).findByBuildingName((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findAllPropertDetails()}
     */
    @Test
    void testFindAllPropertDetails() throws PropertyNotFoundException {
        when(propertyServiceRepository.findAll()).thenReturn(new ArrayList<>());
        assertThrows(PropertyNotFoundException.class, () -> propertyServiceImpl.findAllPropertDetails());
        verify(propertyServiceRepository).findAll();
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findAllPropertDetails()}
     */
    @Test
    void testFindAllPropertDetails2() throws PropertyNotFoundException {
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

        ArrayList<Property> propertyList = new ArrayList<>();
        propertyList.add(property);
        when(propertyServiceRepository.findAll()).thenReturn(propertyList);
        assertEquals(1, propertyServiceImpl.findAllPropertDetails().size());
        verify(propertyServiceRepository).findAll();
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findAllPropertDetails()}
     */
    @Test
    void testFindAllPropertDetails3() throws PropertyNotFoundException {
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
        property1.setLevel(59);
        property1.setNumberOfRooms(1000);
        property1.setPrice(10.0f);
        property1.setPropertyId("42");
        property1.setPropertyImages(new ArrayList<>());
        property1.setPropertyType(Property.PropertyType.plot);
        property1.setStatus(Property.Status.booked);

        ArrayList<Property> propertyList = new ArrayList<>();
        propertyList.add(property1);
        propertyList.add(property);
        when(propertyServiceRepository.findAll()).thenReturn(propertyList);
        assertEquals(2, propertyServiceImpl.findAllPropertDetails().size());
        verify(propertyServiceRepository).findAll();
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findAllPropertDetails()}
     */
   /** @Test
    void testFindAllPropertDetails4() throws PropertyNotFoundException {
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
        property1.setLevel(59);
        property1.setNumberOfRooms(1000);
        property1.setPrice(10.0f);
        property1.setPropertyId("42");
        property1.setPropertyImages(new ArrayList<>());
        property1.setPropertyType(Property.PropertyType.plot);
        property1.setStatus(Property.Status.booked);

        Address address2 = new Address();
        address2.setCity("Oxford");
        address2.setLocality("Locality");
        address2.setPincode("Pincode");
        address2.setPropertyNumber("42");
        address2.setState("MD");

        Property property2 = new Property();
        property2.setAddress(address2);
        property2.setArea(10.0d);
        property2.setAreaDetails(Property.AreaDetails.square_ft);
        property2.setBuildingName("Building Name");
        property2.setEmailId("42");
        property2.setLevel(59);
        property2.setNumberOfRooms(1000);
        property2.setPrice(10.0f);
        property2.setPropertyId("42");
        property2.setPropertyImages(new ArrayList<>());
        property2.setPropertyType(Property.PropertyType.plot);
        property2.setStatus(Property.Status.booked);

        ArrayList<Property> propertyList = new ArrayList<>();
        propertyList.add(property2);
        propertyList.add(property1);
        propertyList.add(property);
        when(propertyServiceRepository.findAll()).thenReturn(propertyList);
        assertEquals(2, propertyServiceImpl.findAllPropertDetails().size());
        verify(propertyServiceRepository).findAll();
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findPropertyById(String)}
     */
    @Test
    void testFindPropertyById() throws PropertyNotFoundException {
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
        Optional<Property> ofResult = Optional.of(property);
        when(propertyServiceRepository.findById((String) any())).thenReturn(ofResult);
        assertSame(property, propertyServiceImpl.findPropertyById("42"));
        verify(propertyServiceRepository).findById((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#findPropertyById(String)}
     */
    @Test
    void testFindPropertyById2() throws PropertyNotFoundException {
        when(propertyServiceRepository.findById((String) any())).thenReturn(Optional.empty());
        assertThrows(PropertyNotFoundException.class, () -> propertyServiceImpl.findPropertyById("42"));
        verify(propertyServiceRepository).findById((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#deleteAllData()}
     */
    @Test
    void testDeleteAllData() {
        doNothing().when(propertyServiceRepository).deleteAll();
        propertyServiceImpl.deleteAllData();
        verify(propertyServiceRepository).deleteAll();
    }

    /**
     * Method under test: {@link PropertyServiceImpl#deleteById(String)}
     */
    @Test
    void testDeleteById() throws PropertyNotFoundException {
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
        Optional<Property> ofResult = Optional.of(property);
        doNothing().when(propertyServiceRepository).deleteById((String) any());
        when(propertyServiceRepository.findById((String) any())).thenReturn(ofResult);
        propertyServiceImpl.deleteById("42");
        verify(propertyServiceRepository).findById((String) any());
        verify(propertyServiceRepository).deleteById((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#deleteById(String)}
     */
    @Test
    void testDeleteById2() throws PropertyNotFoundException {
        doNothing().when(propertyServiceRepository).deleteById((String) any());
        when(propertyServiceRepository.findById((String) any())).thenReturn(Optional.empty());
        assertThrows(PropertyNotFoundException.class, () -> propertyServiceImpl.deleteById("42"));
        verify(propertyServiceRepository).findById((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#updateProperty(Property)}
     */
    @Test
    void testUpdateProperty() {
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
        ArrayList<String> stringList = new ArrayList<>();
        property.setPropertyImages(stringList);
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);
        when(propertyServiceRepository.save((Property) any())).thenReturn(property);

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
        propertyServiceImpl.updateProperty(property1);
        verify(propertyServiceRepository).save((Property) any());
        assertEquals(address, property1.getAddress());
        assertEquals(Property.Status.booked, property1.getStatus());
        assertEquals(10.0d, property1.getArea());
        assertEquals("Building Name", property1.getBuildingName());
        assertEquals(10.0f, property1.getPrice());
        assertEquals("42", property1.getPropertyId());
        assertEquals("42", property1.getEmailId());
        assertEquals(stringList, property1.getPropertyImages());
        assertEquals(Property.PropertyType.plot, property1.getPropertyType());
        assertEquals(Property.AreaDetails.square_ft, property1.getAreaDetails());
        assertEquals(1, property1.getLevel());
        assertEquals(1000, property1.getNumberOfRooms());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#searchByLocation(String)}
     */
    @Test
    void testSearchByLocation() throws PropertyNotFoundException {
        when(propertyServiceRepository.findAllByAddressCity((String) any())).thenReturn(new ArrayList<>());
        assertThrows(PropertyNotFoundException.class, () -> propertyServiceImpl.searchByLocation("Location"));
        verify(propertyServiceRepository).findAllByAddressCity((String) any());
    }

    /**
     * Method under test: {@link PropertyServiceImpl#searchByLocation(String)}
     */
    @Test
    void testSearchByLocation2() throws PropertyNotFoundException {
        Address address = new Address();
        address.setCity("Oxford");
        address.setLocality("No properties found in given location");
        address.setPincode("No properties found in given location");
        address.setPropertyNumber("42");
        address.setState("MD");

        Property property = new Property();
        property.setAddress(address);
        property.setArea(10.0d);
        property.setAreaDetails(Property.AreaDetails.square_ft);
        property.setBuildingName("No properties found in given location");
        property.setEmailId("42");
        property.setLevel(1);
        property.setNumberOfRooms(1000);
        property.setPrice(10.0f);
        property.setPropertyId("42");
        property.setPropertyImages(new ArrayList<>());
        property.setPropertyType(Property.PropertyType.plot);
        property.setStatus(Property.Status.booked);

        ArrayList<Property> propertyList = new ArrayList<>();
        propertyList.add(property);
        when(propertyServiceRepository.findAllByAddressCity((String) any())).thenReturn(propertyList);
        List<Property> actualSearchByLocationResult = propertyServiceImpl.searchByLocation("Location");
        assertSame(propertyList, actualSearchByLocationResult);
        assertEquals(1, actualSearchByLocationResult.size());
        verify(propertyServiceRepository).findAllByAddressCity((String) any());
    }
}

