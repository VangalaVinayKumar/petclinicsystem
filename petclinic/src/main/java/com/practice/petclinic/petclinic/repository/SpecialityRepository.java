package com.practice.petclinic.petclinic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.petclinic.petclinic.entity.Speciality;

@Repository
public interface SpecialityRepository extends JpaRepository<Speciality, Long>{

}
