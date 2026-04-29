package io.github.louis.lavalle.controller;

import io.github.louis.lavalle.model.Greeting;
import io.github.louis.lavalle.service.SaludarService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludarController {
    private final SaludarService greetingService;

    public SaludarController(SaludarService greetingService) {
        this.greetingService = greetingService;
    }

	@GetMapping("/greeting")
	public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
		return greetingService.createGreeting(name);
	}
}
