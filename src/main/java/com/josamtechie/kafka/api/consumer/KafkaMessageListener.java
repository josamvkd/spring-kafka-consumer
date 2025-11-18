package com.josamtechie.kafka.api.consumer;

import com.josamtechie.kafka.api.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener
{
    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);

//    @KafkaListener(topics = "josamtechie-demo-event")
//    public void consumeMessageFromTopic(String message)
//    {
//        log.info("Consumer1 consume the message {} ",message);
//    }

    @KafkaListener(topics = "josamtechie-demo-event1")
    public void consumeEventsFromTopic(Customer customer)
    {
        log.info("Consumer consume the events {} ",customer.toString());
    }



}
