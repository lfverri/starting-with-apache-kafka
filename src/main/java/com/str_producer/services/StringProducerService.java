package com.str_producer.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Log4j2
@RequiredArgsConstructor
@Service
public class StringProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message) {
        log.info("Sending message: {}", message);
        kafkaTemplate.send("str-topic", message);
//                .whenComplete((result, ex) -> {
//                    if (ex == null) {
//                        log.info("Message sent successfully: {}", message);
//                        log.info("Topic: {}, Partition: {}, Offset: {}",
//                                result.getRecordMetadata().topic(),
//                                result.getRecordMetadata().partition(),
//                                result.getRecordMetadata().offset());
//                    } else {
//                        log.error("Failed to send message '{}'", message, ex);
//                    }
//                });
    }
}
