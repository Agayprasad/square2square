package com.stackroute.config;

import com.stackroute.dto.BookProperty;
import com.stackroute.dto.BookingEmail;
import com.stackroute.dto.SlotDetails;
import com.stackroute.dto.SlotEmail;
import com.stackroute.service.EmailService;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
@Slf4j
@NoArgsConstructor
public class Consumer {

    @Autowired
    private EmailService service;

    @RabbitListener(bindings = @QueueBinding(exchange = @Exchange(MessageConfiguration.DIRECT_EXCHANGE), value = @Queue(MessageConfiguration.SLOT_QUEUE)) /*queues = MessageConfiguration.SLOT_QUEUE*/)
    public void getSlotEmailFromRabbitMq(SlotDetails slotDetails) {

        SlotEmail slotEmail = new SlotEmail();

        slotEmail.setSlotId(slotDetails.getSlotId());
        slotEmail.setOwnerEmailId(slotDetails.getOwnerEmailId());
        slotEmail.setCustomerEmailId(slotDetails.getCustomerEmailId());
        slotEmail.setPropertyId(slotDetails.getPropertyId());
        slotEmail.setDate(slotDetails.getBookingDate());
        slotEmail.setAddress(slotDetails.getBuildingName());
        slotEmail.setStartTime(slotDetails.getStartTime());
        slotEmail.setEndTime(slotDetails.getEndTime());

        log.info("Sending confirmation mail of slot booking to user...");
        service.sendSlotEmail(slotEmail);

    }

    @RabbitListener(bindings = @QueueBinding(exchange = @Exchange(MessageConfiguration.DIRECT_EXCHANGE), value = @Queue(MessageConfiguration.BOOKPROPERTY_QUEUE))/*queues = MessageConfiguration.BOOKPROPERTY_QUEUE*/)
    public void getPropertyBookingEmailFromRabbitMq(BookProperty bookProperty) {

        BookingEmail bookingEmail = new BookingEmail();

        bookingEmail.setOwnerEmailId(bookProperty.getOwnerEmailId());
        bookingEmail.setCustomerEmailId(bookProperty.getCustomerEmailId());
        bookingEmail.setPropertyId(bookProperty.getPropertyId());
        bookingEmail.setBuildingName(bookProperty.getBuildingName());
        bookingEmail.setPrice(bookProperty.getPrice());
        bookingEmail.setAddress(bookProperty.getAddress());
        bookingEmail.setPropertytype(bookProperty.getPropertytype());
        bookingEmail.setAreaDetails(bookProperty.getAreaDetails());
        bookingEmail.setAreaType(bookProperty.getAreaType());
        bookingEmail.setStatus(bookProperty.getStatus());
        bookingEmail.setLevel(bookProperty.getLevel());
        bookingEmail.setArea(bookProperty.getArea());
        bookingEmail.setAmountPaid(bookProperty.getAmountPaid());

        log.info("Sending confirmation mail of property booking to user...{}",bookingEmail.toString());
        service.sendBookingEmail(bookingEmail);

    }
}

