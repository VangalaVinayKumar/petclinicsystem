package com.practice.petclinic.petclinic.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
@Entity
public class Speciality {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="speciality_id")
    private Long id;
    
    @Column(name="speciality_name")
    private String name;

    @ManyToMany(mappedBy = "specialties")
    @JsonIgnore
    private Set<Veterinarian> vets;

	public Speciality() {
		super();
	}

	public Speciality(Long id, String name, Set<Veterinarian> vets) {
		super();
		this.id = id;
		this.name = name;
		this.vets = vets;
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

	public Set<Veterinarian> getVets() {
		return vets;
	}

	public void setVets(Set<Veterinarian> vets) {
		this.vets = vets;
	}

	@Override
	public String toString() {
		return "Specialities [id=" + id + ", name=" + name + ", vets=" + vets + "]";
	}
    
    
    // getters and setters
}