package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.stackroute.model.Offer;
import com.stackroute.repository.OfferRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {OfferServiceImp.class})
@ExtendWith(SpringExtension.class)
class OfferServiceImpTest {
    @MockBean
    private OfferRepository offerRepository;

    @Autowired
    private OfferServiceImp offerServiceImp;

    /**
     * Method under test: {@link OfferServiceImp#addOffer(Offer)}
     */
    @Test
    void testAddOffer() {
        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        when(offerRepository.save((Offer) any())).thenReturn(offer);

        Offer offer1 = new Offer();
        offer1.setCouponCode("Coupon Code");
        offer1.setOfferId("42");
        offer1.setOfferImages("Offer Images");
        offer1.setOfferType("Offer Type");
        offer1.setTermsAndConditions("Terms And Conditions");
        offer1.setValidity(1);
        offerServiceImp.addOffer(offer1);
        verify(offerRepository).save((Offer) any());
        assertEquals("Coupon Code", offer1.getCouponCode());
        assertEquals(1, offer1.getValidity());
        assertEquals("Terms And Conditions", offer1.getTermsAndConditions());
        assertEquals("Offer Type", offer1.getOfferType());
        assertEquals("Offer Images", offer1.getOfferImages());
        assertEquals("42", offer1.getOfferId());
        assertTrue(offerServiceImp.findAllOffers().isEmpty());
    }

    /**
     * Method under test: {@link OfferServiceImp#findAllOffers()}
     */
    @Test
    void testFindAllOffers() {
        ArrayList<Offer> offerList = new ArrayList<>();
        when(offerRepository.findAll()).thenReturn(offerList);
        List<Offer> actualFindAllOffersResult = offerServiceImp.findAllOffers();
        assertSame(offerList, actualFindAllOffersResult);
        assertTrue(actualFindAllOffersResult.isEmpty());
        verify(offerRepository).findAll();
    }

    /**
     * Method under test: {@link OfferServiceImp#findOfferByID(String)}
     */
    @Test
    void testFindOfferByID() {
        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        Optional<Offer> ofResult = Optional.of(offer);
        when(offerRepository.findById((String) any())).thenReturn(ofResult);
        assertSame(offer, offerServiceImp.findOfferByID("42"));
        verify(offerRepository).findById((String) any());
    }

    /**
     * Method under test: {@link OfferServiceImp#findOfferByID(String)}
     */
    @Test
    @Disabled("TODO: Complete this test")
    void testFindOfferByID2() {
        // TODO: Complete this test.
        //   Reason: R013 No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.util.NoSuchElementException: No value present
        //       at java.util.Optional.get(Optional.java:148)
        //       at com.stackroute.service.OfferServiceImp.findOfferByID(OfferServiceImp.java:35)
        //   See https://diff.blue/R013 to resolve this issue.

        when(offerRepository.findById((String) any())).thenReturn(Optional.empty());
        offerServiceImp.findOfferByID("42");
    }

    /**
     * Method under test: {@link OfferServiceImp#deleteOffer(String)}
     */
    @Test
    void testDeleteOffer() {
        doNothing().when(offerRepository).deleteById((String) any());
        offerServiceImp.deleteOffer("42");
        verify(offerRepository).deleteById((String) any());
        assertTrue(offerServiceImp.findAllOffers().isEmpty());
    }

    /**
     * Method under test: {@link OfferServiceImp#updatsOffer(Offer)}
     */
    @Test
    void testUpdatsOffer() {
        Offer offer = new Offer();
        offer.setCouponCode("Coupon Code");
        offer.setOfferId("42");
        offer.setOfferImages("Offer Images");
        offer.setOfferType("Offer Type");
        offer.setTermsAndConditions("Terms And Conditions");
        offer.setValidity(1);
        when(offerRepository.save((Offer) any())).thenReturn(offer);

        Offer offer1 = new Offer();
        offer1.setCouponCode("Coupon Code");
        offer1.setOfferId("42");
        offer1.setOfferImages("Offer Images");
        offer1.setOfferType("Offer Type");
        offer1.setTermsAndConditions("Terms And Conditions");
        offer1.setValidity(1);
        offerServiceImp.updatsOffer(offer1);
        verify(offerRepository).save((Offer) any());
        assertEquals("Coupon Code", offer1.getCouponCode());
        assertEquals(1, offer1.getValidity());
        assertEquals("Terms And Conditions", offer1.getTermsAndConditions());
        assertEquals("Offer Type", offer1.getOfferType());
        assertEquals("Offer Images", offer1.getOfferImages());
        assertEquals("42", offer1.getOfferId());
        assertTrue(offerServiceImp.findAllOffers().isEmpty());
    }
}

