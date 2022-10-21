package com.stackroute.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MessageConfiguration {

    public static final String SLOT_QUEUE = "slot_queue";
    public static final String SLOT_EXCHANGE = "slot_exchange";
    public static final String SLOT_ROUTING = "slot_routing";

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return  new Jackson2JsonMessageConverter();
    }

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(SLOT_EXCHANGE);
    }

    @Bean
    public Queue queue() {
        return new Queue(SLOT_QUEUE, false);
    }

    @Bean
    public Binding bindingSlot(Queue slotQueue, DirectExchange exchange) {
        return BindingBuilder.bind(slotQueue).to(exchange).with(SLOT_ROUTING);
    }


}
