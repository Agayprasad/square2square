package com.stackroute.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.stackroute.model.BookProperty;
import com.stackroute.model.Status;
import com.stackroute.service.BookingService;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.*;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(MockitoJUnitRunner.class)
public class ControllerTest {

    private MockMvc mockMvc;

    ObjectMapper objectMapper = new ObjectMapper();
    ObjectWriter objectWriter = objectMapper.writer();

    @Mock
    private BookingService bookingService;

    @InjectMocks
    private PropertyBookingController propertyBookingController;

    List<String> images = new ArrayList<>();
//    BookProperty RECORD_1 = new BookProperty(1,5000000, images.add("front"),2500000,
//            "owner@gmail.com", "customer@gmail.com", Status.Booked);

    @Before
    public void setUp(){
        MockitoAnnotations.initMocks(this);
        this.mockMvc = MockMvcBuilders.standaloneSetup(propertyBookingController).build();
    }



    @Test
    @DisplayName("Get /findById Test - Success ")
    public void getallProperties() throws Exception{
        images.add("Front");
        images.add("Back");
        BookProperty RECORD_1 = new BookProperty("S2S01",5000000, images,2500000,
            "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty RECORD_2 = new BookProperty("S2S02",6000000, images,3000000,
                "owner2@gmail.com", "customer2@gmail.com", Status.Paid);

        BookProperty RECORD_3 = new BookProperty("S2S03",7000000, images,3500000,
                "owner3@gmail.com", "customer3@gmail.com", Status.Canceled);


        Mockito.when(bookingService.findPropertyById (RECORD_1.getPropertyId()))
                .thenReturn(java.util.Optional.of(RECORD_1));

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/api/v6/findPropertiesById/S2S01")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$",notNullValue()))
                .andExpect(jsonPath("$.ownerEmailId",is("owner1@gmail.com")));
    }


    @Test
    @DisplayName("Get /findBookingsByOwnerEmailId/owner@gmail.com Test - Success ")
    public void propertByOwnerEmailId() throws Exception{
        images.add("Front");
        images.add("Back");
        BookProperty RECORD_1 = new BookProperty("S2S01",5000000, images,2500000,
                "owner@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty RECORD_2 = new BookProperty("S2S02",6000000, images,3000000,
                "owner@gmail.com", "customer2@gmail.com", Status.Paid);

        BookProperty RECORD_3 = new BookProperty("S2S03",7000000, images,3500000,
                "owner@gmail.com", "customer3@gmail.com", Status.Canceled);

        List<BookProperty> records = new ArrayList<>();
        records.add(RECORD_1);
        records.add(RECORD_2);
        records.add(RECORD_3);

        Mockito.when(bookingService.findBookingByEmailId(RECORD_1.getOwnerEmailId()))
                .thenReturn(records);
        mockMvc.perform(MockMvcRequestBuilders
                .get("/api/v6/findBookingsByOwnerEmailId/owner@gmail.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$",hasSize(3)))
                .andExpect(jsonPath("$[0].ownerEmailId",is("owner@gmail.com")))
                .andExpect(jsonPath("$[1].ownerEmailId",is("owner@gmail.com")));
    }

    @Test
    @DisplayName("Get /findBookingsByCustomerEmailId/customer@gmail.com Test - Success ")
    public void propertByCustomerEmailId() throws Exception{
        images.add("Front");
        images.add("Back");
        BookProperty RECORD_1 = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer@gmail.com", Status.Booked);

        BookProperty RECORD_2 = new BookProperty("S2S02",6000000, images,3000000,
                "owner2@gmail.com", "customer@gmail.com", Status.Paid);

        BookProperty RECORD_3 = new BookProperty("S2S03",7000000, images,3500000,
                "owner3@gmail.com", "customer@gmail.com", Status.Canceled);

        List<BookProperty> records = new ArrayList<>();
        records.add(RECORD_1);
        records.add(RECORD_2);
        records.add(RECORD_3);

        Mockito.when(bookingService.findBookPropertyByCustomer(RECORD_1.getCustomerEmailId()))
                .thenReturn(records);
        mockMvc.perform(MockMvcRequestBuilders
                        .get("/api/v6/findBookingsByCustomerEmailId/customer@gmail.com")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$",hasSize(3)))
                .andExpect(jsonPath("$[0].customerEmailId",is("customer@gmail.com")))
                .andExpect(jsonPath("$[1].customerEmailId",is("customer@gmail.com")));
    }

//    @Test
//    @DisplayName("Booking property ")
//    public void bookPropertyById() throws Exception{
//        BookProperty RECORD_2 = new BookProperty("S2S02",6000000, images,0,
//                "owner2@gmail.com", "customer2@gmail.com", Status.Booked);
//
//        BookProperty updateRecord = BookProperty.builder()
//                .propertyId("S2S02")
//                .propertyValue(6000000)
//                .propertyImages(images)
//                .amountPaid(4000000)
//                .ownerEmailId("owner2@gmail.com")
//                .customerEmailId("customer2@gmail.com")
//                .status(Status.Booked)
//                .build();
//
//        String updateContent = objectWriter.writeValueAsString(updateRecord);
//
//        Mockito.when(bookingService.bookProperty(RECORD_2.getPropertyId(),RECORD_2))
//                .thenReturn(Optional.ofNullable(updateRecord));
//
////        MockHttpServletRequestBuilder mockrequest = MockMvcRequestBuilders
////                .patch("/api/v6/BookProperty/S2S02")
////                .contentType(MediaType.APPLICATION_JSON)
////                .accept(MediaType.APPLICATION_JSON)
////                .content(updateContent);
//
////        mockMvc.perform(mockrequest)
////                .andExpect(status().isOk())
////                .andExpect(jsonPath("$", notNullValue()))
////                .andExpect(jsonPath("$.amountPaid",is(4000000)));
//
//        mockMvc.perform(MockMvcRequestBuilders
//                        .patch("/api/v6/BookProperty/S2S02")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", notNullValue()))
//                .andExpect(jsonPath("$.amountPaid",is(4000000)));
//
//    }
}
