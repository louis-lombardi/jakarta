package io.github.louis.lavalle.services;

import org.springframework.stereotype.Service;
import io.github.louis.lavalle.services.OrderRepository;
import io.github.louis.lavalle.models.Order;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> getOrdersByUser(String userId) {
        return repository.findByUserId(userId);
    }

     public Order getOrder(String id) {
        Order order = repository.findById(id).orElse(null);
        return order;        
    }
}

/*{
  "query": "query {user(id: \"1\") {name orders {total id}}}"
}
*/