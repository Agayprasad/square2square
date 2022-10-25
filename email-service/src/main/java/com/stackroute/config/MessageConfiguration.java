package com.stackroute.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MessageConfiguration {

    public static final String SLOT_QUEUE = "slot_queue";
    public static final String SLOT_ROUTING = "slot_routing";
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
    public Queue slotQueue() {
        return new Queue(SLOT_QUEUE, false);
    }

    @Bean
    public Queue propertyBookingQueue() {
        return new Queue(BOOKPROPERTY_QUEUE/*, false*/);
    }

    @Bean
    public Binding bindingSlot() {
        return BindingBuilder.bind(slotQueue()).to(directExchange()).with(SLOT_ROUTING);
    }

    @Bean
    public Binding bindingBookingProperty() {
        return BindingBuilder.bind(propertyBookingQueue()).to(directExchange()).with(BOOKPROPERTY_ROUTING);
    }


}
