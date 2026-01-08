package io.github.louis.lavalle.service;

import io.github.louis.lavalle.model.Greeting;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class SaludarService {

  	private static final String template = "Hellooooooo, %s!";
  	private final AtomicLong counter = new AtomicLong();

	public Greeting createGreeting(String name) {
		return new Greeting(counter.incrementAndGet(), template.formatted(name));
    }
}