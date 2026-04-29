package io.github.louis.lavalle.services;

import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.StringRedisTemplate;
import io.github.louis.lavalle.models.Gorilla;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class RedisService {

    private final StringRedisTemplate redis;
    private final ObjectMapper mapper = new ObjectMapper();

    public RedisService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public void set(String key, String value) {
        redis.opsForValue().set(key, value);
    }

    public String get(String key) {
        return redis.opsForValue().get(key);
    }

    public void setGorilla(String key, Gorilla gorilla) {
        try {
            String json = mapper.writeValueAsString(gorilla);
            redis.opsForValue().set(key, json);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Gorilla getGorilla(String key) {
        try {
            String json = redis.opsForValue().get(key);
            if (json == null) {
                return null;
            }
            return mapper.readValue(json, Gorilla.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addToZSet(String key, String value, long score) {
        redis.opsForZSet().add(key, value, score);
    }

    public void removeOld(String key, long min, long max) {
        redis.opsForZSet().removeRangeByScore(key, min, max);
    }

    public Long count(String key) {
        return redis.opsForZSet().zCard(key);
    }

    public void expire(String key, long seconds) {
        redis.expire(key, java.time.Duration.ofSeconds(seconds));
    }
}