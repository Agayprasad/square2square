package com.stackroute.controller;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.model.Offer;
import com.stackroute.service.OfferServiceImp;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {OfferController.class})
@ExtendWith(SpringExtension.class)
class OfferControllerTest {
    @Autowired
    private OfferController offerController;

    @MockBean
    private OfferServiceImp offerServiceImp;

    @Test
    void testAddOffer() throws Exception {
        doNothing().when(offerServiceImp).addOffer((Offer) any());

        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        String content = (new ObjectMapper()).writeValueAsString(offer);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/v3/addOffer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void testDeleteoffer() throws Exception {
        doNothing().when(offerServiceImp).deleteOffer((String) any());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/api/v3/deleteOfferById/{id}",
                "42");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void testDeleteoffer2() throws Exception {
        doNothing().when(offerServiceImp).deleteOffer((String) any());
        MockHttpServletRequestBuilder deleteResult = MockMvcRequestBuilders.delete("/api/v3/deleteOfferById/{id}", "42");
        deleteResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(deleteResult)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void testGetAllBook() throws Exception {
        when(offerServiceImp.findAllOffers()).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v3/findAll");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    @Test
    void testGetAllBook2() throws Exception {
        when(offerServiceImp.findAllOffers()).thenReturn(new ArrayList<>());
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v3/findAll");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("[]"));
    }

    @Test
    void testGetOfferById() throws Exception {
        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        when(offerServiceImp.findOfferByID((String) any())).thenReturn(offer);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v3/findbyid/{id}", "42");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content()
                        .string(
                                "{\"offerId\":\"42\",\"offerType\":\"Offer Type\",\"validity\":1,\"offerImages\":\"Offer Images\",\"couponCode\":\"Coupon"
                                        + " Code\",\"termsAndConditions\":\"Terms And Conditions\"}"));
    }

    @Test
    void testUpdateoffers() throws Exception {
        doNothing().when(offerServiceImp).updatsOffer((Offer) any());

        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        String content = (new ObjectMapper()).writeValueAsString(offer);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/api/v3/update/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void testWelcome() throws Exception {
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v3/");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Offer Service "));
    }

    @Test
    void testWelcome2() throws Exception {
        MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/v3/");
        getResult.characterEncoding("Encoding");
        MockMvcBuilders.standaloneSetup(offerController)
                .build()
                .perform(getResult)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
                .andExpect(MockMvcResultMatchers.content().string("Welcome to Square 2 Square Application Offer Service "));
    }
}

