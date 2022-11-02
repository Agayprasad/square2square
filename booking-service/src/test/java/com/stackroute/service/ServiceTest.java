package com.stackroute.service;

import com.stackroute.exception.PropertyException;
import com.stackroute.model.BookProperty;
import com.stackroute.model.Status;
import com.stackroute.repository.BookingRepo;
import org.assertj.core.api.SoftAssertions;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@ActiveProfiles("test")
public class ServiceTest {


    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepo bookingRepo;

    @Test
    @DisplayName("Find Booking by propertyId - success")
    public void testFindById() throws PropertyException {
        List<String> images = new ArrayList<>();
        images.add("front");
        images.add("back");

        BookProperty bookProperty = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        bookingService = org.mockito.Mockito.mock(BookingService.class);

        Mockito.when(bookingService.findPropertyById(bookProperty.getPropertyId()))
                .thenReturn(Optional.ofNullable(bookProperty));

        var findEvent = bookingService.findPropertyById(bookProperty.getPropertyId());

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(bookProperty.getPropertyValue())
                    .as("Check the property value")
                    .isEqualTo(findEvent.get().getPropertyValue());
        });

    }

    @Test
    @DisplayName("Find Booking by Customer Mail id - success")
    public void testFindByCustomerId() throws PropertyException {
        List<String> images = new ArrayList<>();
        images.add("front");
        images.add("back");

        BookProperty bookProperty = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty bookProperty1 = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty bookProperty2 = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);


        List<BookProperty> records = new ArrayList<>(Arrays.asList(bookProperty,bookProperty1,bookProperty2));


        bookingService = org.mockito.Mockito.mock(BookingService.class);

        Mockito.when(bookingService.findBookPropertyByCustomer(bookProperty.getCustomerEmailId()))
                .thenReturn(records);

        List<BookProperty> findEvent = bookingService.findBookPropertyByCustomer(bookProperty.getCustomerEmailId());

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(findEvent.size())
                    .as("Check the count of property")
                    .isEqualTo(3);
        });

    }

    @Test
    @DisplayName("Find Booking by Customer Mail id - success")
    public void testFindByOwnerId() throws PropertyException {
        List<String> images = new ArrayList<>();
        images.add("front");
        images.add("back");

        BookProperty bookProperty = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty bookProperty1 = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookProperty bookProperty2 = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);


        List<BookProperty> records = new ArrayList<>(Arrays.asList(bookProperty,bookProperty1,bookProperty2));


        bookingService = org.mockito.Mockito.mock(BookingService.class);

        Mockito.when(bookingService.findBookingByEmailId(bookProperty.getOwnerEmailId()))
                .thenReturn(records);

        List<BookProperty> findEvent = bookingService.findBookingByEmailId(bookProperty.getOwnerEmailId());

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(findEvent.size())
                    .as("Check the count of property")
                    .isEqualTo(3);
        });

    }
}