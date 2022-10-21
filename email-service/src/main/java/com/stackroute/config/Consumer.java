package com.stackroute.config;

import com.stackroute.dto.SlotDetails;
import com.stackroute.dto.SlotEmail;
import com.stackroute.service.EmailService;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
@Slf4j
@NoArgsConstructor
public class Consumer {

    @Autowired
    private EmailService service;

    @RabbitListener(queues = MessageConfiguration.SLOT_QUEUE)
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
}

