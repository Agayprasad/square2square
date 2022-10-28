package com.stackroute.config;

import com.stackroute.model.SlotDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class Producer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessageToRabbitMq(SlotDetails slotDetails) {
        log.info("convert and send data to rabbitmq...");
        rabbitTemplate.convertAndSend(MessageConfiguration.SLOT_EXCHANGE, MessageConfiguration.SLOT_ROUTING_KEY, slotDetails);
    }
}
