package io.github.louis.lavalle.controller;

import org.springframework.web.client.RestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.http.MediaType;


@RestController
public class ExpediaController {
    private final RestClient restClient;

    public ExpediaController() {
        this.restClient = RestClient.builder()
            .baseUrl("https://webhook.site")
            .build();
    }

	@GetMapping("/expedia")
	public String send_expedia(@RequestParam(defaultValue = "World") String name) {
        String body = restClient
            .get().uri("/155fdf80-8860-4ea4-9600-ed8dc9ccf22e")
            .retrieve()
            .body(String.class);
        return body;
    }

    @GetMapping("/expedia2")
	public String send_expedia2(@RequestParam(defaultValue = "World") String name) {
        Map<String, Object> payload = Map.of(
        "ff", 9
        );
        String body = restClient.post().uri("/155fdf80-8860-4ea4-9600-ed8dc9ccf22e")
            .contentType(MediaType.APPLICATION_JSON).body(payload)
            .retrieve()
            .body(String.class);
        return body;
    }
}
