package com.stackroute.config;

import com.stackroute.model.BookProperty;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookingPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessageToRabbitMq(BookProperty bookProperty) {
        rabbitTemplate.convertAndSend(MessageConfiguration.DIRECT_EXCHANGE, MessageConfiguration.BOOKPROPERTY_ROUTING, bookProperty);
    }
}
