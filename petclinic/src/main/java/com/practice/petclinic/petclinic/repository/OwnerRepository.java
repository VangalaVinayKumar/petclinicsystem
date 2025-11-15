package com.practice.petclinic.petclinic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.petclinic.petclinic.entity.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {
	List<Owner> findByLastName(String lastName);
	
}