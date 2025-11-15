package com.practice.petclinic.petclinic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PetType {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="pet_type_id")
    private Long id;
    
    @Column(name="pet_type_name")
    private String name;
    
    
	public PetType() {
		super();
	}


	public PetType(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	@Override
	public String toString() {
		return "PetType [id=" + id + ", name=" + name + "]";
	}
    
    
    // getters and setters
	
}