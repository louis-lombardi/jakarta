package io.github.louis.lavalle.controller;

import io.github.louis.lavalle.services.RedisService;
import io.github.louis.lavalle.models.Tomato;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import io.github.louis.lavalle.services.GorillaRepository;
import io.github.louis.lavalle.services.UserRepository;
import io.github.louis.lavalle.services.OrderRepository;
import io.github.louis.lavalle.models.Gorilla;
import io.github.louis.lavalle.models.User;
import io.github.louis.lavalle.models.Order;
import java.time.Instant;
import java.util.UUID;


@RestController
@RequestMapping("/redis")
public class RedisController {
    private final GorillaRepository gorillaRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    private final RedisService redis;

    public RedisController(RedisService redis, GorillaRepository gorillaRepository,
    UserRepository userRepository, OrderRepository orderRepository) {
        this.redis = redis;
        this.gorillaRepository = gorillaRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;

    }

    //To test Redis
    @PostMapping
    public void store(@RequestBody String bird) {
        redis.set("user:1", bird);
        String cachedValue = redis.get("user:1"); 
        System.out.println(cachedValue);
    }

    @PostMapping("/authenticate")
    public String store(@RequestBody Tomato creds) {
        String redisKey = "rate_limit:user:" + creds.getEmail();
        Long now = Instant.now().getEpochSecond();
        Long windowStart = now - 30;
        redis.removeOld(redisKey, 0, windowStart);
        Long count = redis.count(redisKey);
        if (count != null && count >= 5) {
            return "TOO MUCH REQUESTS";
        }
        redis.addToZSet(redisKey, UUID.randomUUID().toString(), now);
        redis.expire(redisKey, 60);
        String sessionId = UUID.randomUUID().toString();
        String redisKey2 = "sessions:" + sessionId;
        redis.set(redisKey2, creds.getEmail());
        return "OK! You have currently" + count + " requests. your session id is " + sessionId;
    }

    @PostMapping("/order")
    public String order(@RequestBody String sessionId) {
        String redisKey = "sessions:" + sessionId;
        String email = redis.get(redisKey);
        return(email);
    }

    @PostMapping("/simulate_gorillas")
    public String cachedOrder(){
        gorillaRepository.deleteAll();
        gorillaRepository.save(new Gorilla("Chimp", "Champ"));
        gorillaRepository.save(new Gorilla("Bingo", "Bongo"));
        gorillaRepository.save(new Gorilla("Uba", "Tuba"));
        gorillaRepository.save(new Gorilla("Sagui", "Sagua"));
        gorillaRepository.save(new Gorilla("Oran", "Utan"));
        gorillaRepository.save(new Gorilla("Bulu", "Bolo"));
        return "ok";
    }

    @PostMapping("/simulate_orders")
    public String new_orders(){
        userRepository.save(new User("1", "Louis", "louis@test.com",0.0));
        userRepository.save(new User("2", "Alice", "alice@test.com",0.0));
        orderRepository.save(new Order("101", "1", 100.5));
        orderRepository.save(new Order("102", "1", 250.0));
        orderRepository.save(new Order("103", "2", 75.9));
        return "ok";
    }

    @GetMapping("/cached_order")
    public Gorilla cachedOrder(@RequestBody String firstName){        
        String key = "gorilla:" + firstName;
        Gorilla cachedGorilla = redis.getGorilla(key);
        if (cachedGorilla != null) {
            System.out.println("🔥 CACHE HIT");
            return cachedGorilla;
        }
        System.out.println("💾 DB HIT");
        Gorilla gorilla = gorillaRepository.findByFirstName(firstName);
        redis.setGorilla(key, gorilla);
        redis.expire(key, 10);
        return gorilla;
    }

}






