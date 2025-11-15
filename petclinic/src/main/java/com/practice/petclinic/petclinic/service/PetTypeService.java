package com.practice.petclinic.petclinic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.petclinic.petclinic.entity.PetType;
import com.practice.petclinic.petclinic.repository.PetTypeRepository;

@Service
public class PetTypeService {
	
	@Autowired
    private PetTypeRepository petTypeRepository;


    public List<PetType> getAllPetTypes() {
        return petTypeRepository.findAll();
    }

    public Optional<PetType> addPetType(PetType petType) {
        return Optional.of(petTypeRepository.save(petType));
    }

    public Optional<PetType> updatePetType(Long id, PetType petType) {
        return petTypeRepository.findById(id)
            .map(existingPetType -> {
                existingPetType.setName(petType.getName());
                return petTypeRepository.save(existingPetType);
            });
    }

    public Optional<Boolean> deletePetType(Long id) {
        return petTypeRepository.findById(id)
                .map(petType -> {
                	petTypeRepository.delete(petType);
                    return true;
                });
    }
}