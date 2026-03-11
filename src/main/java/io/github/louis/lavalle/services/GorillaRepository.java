package io.github.louis.lavalle.services;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import io.github.louis.lavalle.models.Gorilla;
import org.springframework.data.mongodb.repository.Query;

public interface GorillaRepository extends MongoRepository<Gorilla, String> {

  Gorilla findByFirstName(String firstName);

  List<Gorilla> findByLastName(String lastName);

  @Query(" { 'firstName': ?0 }")
  List<Gorilla> findWithName(String firstName);

}