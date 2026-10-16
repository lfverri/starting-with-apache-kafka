package com.str_consumer.demo.listeners;

import com.str_consumer.demo.custom.StrConsumerCustomListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class StrConsumerListener {

    @StrConsumerCustomListener(groupId = "group-1")
    public void create(String message,
                       @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
        log.info("::: CREATE ::: partition={} msg={}", partition, message);
    }

  @StrConsumerCustomListener(groupId = "group-1")
    public void log(String message,
                       @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
        log.info("::: LOG ::: partition={} msg={}", partition, message);
    }

    @StrConsumerCustomListener(groupId = "group-2")
    public void history(String message,
                       @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
        log.info("::: HISTORY ::: partition={} msg={}", partition, message);
    }
}
