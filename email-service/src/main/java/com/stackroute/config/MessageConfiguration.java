package com.stackroute.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MessageConfiguration {

    public static final String SLOT_QUEUE = "slot_queue";
    public static final String SLOT_ROUTING_KEY = "slot_routing";
    public static final String SLOT_EXCHANGE = "slot_exchange";
    public static final String BOOKPROPERTY_ROUTING = "bookProperty_routing";
    public static final String BOOKPROPERTY_QUEUE = "bookProperty_queue";
    public static final String DIRECT_EXCHANGE = "direct_exchange";



    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return  new Jackson2JsonMessageConverter();
    }

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(DIRECT_EXCHANGE);
    }

    @Bean
    public DirectExchange slotExchange() {
        return new DirectExchange(SLOT_EXCHANGE);
    }

    @Bean
    public Queue slotQueue() {
        return new Queue(SLOT_QUEUE, true);
    }

    @Bean
    public Queue propertyBookingQueue() {
        return new Queue(BOOKPROPERTY_QUEUE/*, false*/);
    }

    @Bean
    public Binding bindingSlot() {
        return BindingBuilder.bind(slotQueue()).to(slotExchange()).with(SLOT_ROUTING_KEY);
    }

    @Bean
    public Binding bindingBookingProperty() {
        return BindingBuilder.bind(propertyBookingQueue()).to(directExchange()).with(BOOKPROPERTY_ROUTING);
    }


}
