package com.str_consumer.demo.listeners;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class StrConsumerListener {

    @KafkaListener(topics = "str-topic", groupId = "group-0", containerFactory = "strContainerFactory")
    public void create(String message) {
        log.info("CREATE ::: Received message: {}", message);
    }

    @KafkaListener(topics = "str-topic", groupId = "group-1", containerFactory = "strContainerFactory")
    public void log(String message) {
        log.info("LOG ::: Received message: {}", message);
    }

    @KafkaListener(topics = "str-topic", groupId = "group-2", containerFactory = "strContainerFactory")
    public void history(String message) {
        log.info("HISTORY ::: Received message: {}", message);
    }
}
