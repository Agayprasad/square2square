package com.stackroute.config;

import com.stackroute.model.SlotDetails;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Producer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessageToRabbitMq(SlotDetails slotDetails) {
        rabbitTemplate.convertAndSend(MessageConfiguration.DIRECT_EXCHANGE, MessageConfiguration.SLOT_ROUTING, slotDetails);
    }
}
