package io.github.louis.lavalle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.*;
import io.github.louis.lavalle.services.UserService;
import io.github.louis.lavalle.services.OrderService;
import io.github.louis.lavalle.models.User;
import io.github.louis.lavalle.models.Order;

import java.util.List;

@Controller
public class GraphQlController {

    private final UserService userService;
    private final OrderService orderService;

    public GraphQlController(UserService userService,
                                 OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    @QueryMapping
    public User user(@Argument String id) {
        return userService.getUser(id);
    }

    @QueryMapping
    public Order order(@Argument String id) {
        return orderService.getOrder(id);
    }

    @SchemaMapping(typeName = "User", field = "orders")
    public List<Order> orders(User user) {
        return orderService.getOrdersByUser(user.getId());
    }
}