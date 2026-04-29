package io.github.louis.lavalle.services;

import org.springframework.data.mongodb.repository.MongoRepository;
import io.github.louis.lavalle.models.Order;
import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {

    List<Order> findByUserId(String userId);
}