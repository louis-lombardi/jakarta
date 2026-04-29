package io.github.louis.lavalle.controller;

import io.github.louis.lavalle.services.PapaiProducer;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import io.github.louis.lavalle.models.PapaiEvent;


@RestController
@RequestMapping("/papai")
public class PapaiController {

    private final PapaiProducer producer;

    public PapaiController(PapaiProducer producer) {
        this.producer = producer;
    }

    // STRING
    @PostMapping("/string")
    public void createString(@RequestBody String order) {
        producer.sendOrderString(order);
    }

    // JSON
    @PostMapping("/json")
    public void createJson(@RequestBody PapaiEvent order) {
        producer.sendOrderJson(order);
    }
}
