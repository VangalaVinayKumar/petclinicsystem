package com.practice.petclinic.petclinic.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.practice.petclinic.petclinic.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
	
//	@Query("SELECT p FROM Pet p WHERE p.owner.id = :ownerId AND p.id = :petId")
//	Optional<Pet> findPetByOwner(Long ownerId, Long petId);
}