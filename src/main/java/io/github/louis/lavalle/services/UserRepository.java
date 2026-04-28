package io.github.louis.lavalle.services;

import org.springframework.data.mongodb.repository.MongoRepository;
import io.github.louis.lavalle.models.User;

public interface UserRepository extends MongoRepository<User, String> {
}