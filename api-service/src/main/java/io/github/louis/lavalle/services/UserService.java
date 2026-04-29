package io.github.louis.lavalle.services;

import org.springframework.stereotype.Service;
import io.github.louis.lavalle.services.UserRepository;
import io.github.louis.lavalle.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User getUser(String id) {
        User user = repository.findById(id).orElse(null);
        return user;        
    }
}