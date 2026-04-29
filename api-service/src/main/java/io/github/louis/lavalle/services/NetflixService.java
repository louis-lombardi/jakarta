package io.github.louis.lavalle.services;

import io.github.louis.lavalle.model.Greeting;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Service
public class NetflixService {
    private final RestClient restClient;

    public NetflixService() {
        this.restClient = RestClient.builder()
            .baseUrl("https://webhook.site")
            .build();
    }

    @Async("asyncExecutor")
    public CompletableFuture<String> call(String name) throws InterruptedException {
        Thread.sleep(3000);
        return CompletableFuture.completedFuture("user" + name);
    }
}




