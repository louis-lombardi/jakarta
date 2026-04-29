package io.github.louis.lavalle.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Player{ 
    
    @NotNull
	@Size(min=2, max=30)
    private String name;

	@NotNull
	@Min(18)
    private Integer age;

    public String getName() {
		return this.name;
	}

    public void setName(String newName) {
        this.name = newName;
    }

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

    public String toString() {
		return "Person(Name: " + this.name + ", Age: " + this.age + ")";
	}

};
