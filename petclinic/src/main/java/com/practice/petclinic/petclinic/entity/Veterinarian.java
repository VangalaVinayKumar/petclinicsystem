package com.practice.petclinic.petclinic.entity;

import java.util.Set;

import jakarta.persistence.Column;

//import javax.persistence.JoinColumn;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Veterinarian {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="veterinarian_id")
    private Long id;
    
    @Column(name="first_Name")
    private String firstName;
    
    @Column(name="last_Name")
    private String lastName;

    @ManyToMany
//    @Column(name="speciality")
    @JoinTable(name = "vet_specialties",
            joinColumns = {@JoinColumn(name = "veterinarian_id")},
            inverseJoinColumns = {@JoinColumn(name = "speciality_id")})
    private Set<Speciality> specialties;
    
    // getters and setters
    public Veterinarian() {
    }

    // Parameterized constructor
    public Veterinarian(Long id, String firstName, String lastName, Set<Speciality> specialties) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialties = specialties;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Set<Speciality> getSpecialties() {
        return specialties;
    }

    public void setSpecialties(Set<Speciality> specialties) {
        this.specialties = specialties;
    }

	@Override
	public String toString() {
		return "Veterinarian [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", specialties="
				+ specialties + "]";
	}

    

}