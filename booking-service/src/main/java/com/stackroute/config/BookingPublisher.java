package com.stackroute.config;

import com.stackroute.model.BookProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class BookingPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessageToRabbitMq(BookProperty bookProperty) {
        log.info("converting and Sending message to rabbitmq after booking...");
        rabbitTemplate.convertAndSend(MessageConfiguration.DIRECT_EXCHANGE, MessageConfiguration.BOOKPROPERTY_ROUTING, bookProperty);
    }
}
