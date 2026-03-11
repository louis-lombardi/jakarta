package io.github.louis.lavalle.models;
import org.springframework.data.annotation.Id;

public class Gorilla{
    
    
@Id
  public String id;

  public String firstName;
  public String lastName;

  public Gorilla() {}

  public Gorilla(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
  }

  @Override
  public String toString() {
    return String.format(
        "Customer[id=%s, firstName='%s', lastName='%s']",
        id, firstName, lastName);
  }

  public String getId() {
      return id;
  }

  public void setLastName(String name) {
    this.lastName = name;
  }

  public void setFirstName(String name) {
    this.firstName = name;
  }

}
