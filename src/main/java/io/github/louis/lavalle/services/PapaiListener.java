package io.github.louis.lavalle.services;

import org.springframework.stereotype.Service;
import org.springframework.kafka.annotation.KafkaListener;
import io.github.louis.lavalle.models.PapaiEvent;


@Service
public class PapaiListener {

    @KafkaListener(topics = "papai2-topic-string", groupId = "my-group", containerFactory = "stringKafkaListenerFactory")
    public void consume(String message) {
        System.out.println("🔥 RECEIVED: " + message);
    }

    @KafkaListener(topics = "papai2-topic-json", groupId = "my-group", containerFactory = "jsonKafkaListenerFactory")
    public void consume(PapaiEvent message) {
        System.out.println("🔥 RECEIVED: " + message);
    }
}


