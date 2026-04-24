package io.github.louis.lavalle.services;

import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import io.github.louis.lavalle.models.PapaiEvent;



@Service
public class PapaiProducer {

    private final KafkaTemplate<String, String> stringKafkaTemplate;
    private final KafkaTemplate<String, PapaiEvent> jsonKafkaTemplate;


    public PapaiProducer(        @Qualifier("stringKafkaTemplate") KafkaTemplate<String, String> stringKafkaTemplate,
        @Qualifier("jsonKafkaTemplate") KafkaTemplate<String, PapaiEvent> jsonKafkaTemplate) {
        this.stringKafkaTemplate = stringKafkaTemplate;
        this.jsonKafkaTemplate = jsonKafkaTemplate;

    }

    //with string
    public void sendOrderString(String order) {
        stringKafkaTemplate.send("papai2-topic-string", order);
    }

    //with json
    public void sendOrderJson(PapaiEvent order) {
        jsonKafkaTemplate.send("papai2-topic-json", order);
    }
}
