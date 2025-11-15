package com.practice.petclinic.petclinic.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.entity.Visit;
import com.practice.petclinic.petclinic.repository.OwnerRepository;
import com.practice.petclinic.petclinic.repository.PetRepository;
import com.practice.petclinic.petclinic.repository.VisitRepository;

@Service
public class PetService {
	
	@Autowired
	private PetRepository petRepository;
	
	@Autowired
	private OwnerRepository ownerRepository;
	
	@Autowired
	private VisitRepository visitRepository;
	
	
    public Pet getPetById(Long petId) {
        return petRepository.findById(petId).orElse(null);
    }
    
    
    public Optional<Pet> updatePetDetails(Long ownerId, Long petId, Pet petDetails) {
        return ownerRepository.findById(ownerId)
                              .flatMap(owner -> owner.getPets().stream()
                                                      .filter(pet -> pet.getId().equals(petId))
                                                      .findFirst())
                              .map(pet -> {
                                  pet.setName(petDetails.getName());
                                  pet.setBirthDate(petDetails.getBirthDate());
                                  pet.setType(petDetails.getType());
                                  return petRepository.save(pet);
                              });
    }
    
    public boolean deletePet(Long ownerId, Long petId) {
        Optional<Owner> ownerOptional = ownerRepository.findById(ownerId);
        if (ownerOptional.isPresent()) {
            Owner owner = ownerOptional.get();
            boolean removed = owner.getPets().removeIf(pet -> pet.getId().equals(petId));
            if (removed) {
                ownerRepository.save(owner);
                petRepository.deleteById(petId);
                return true;
            }
        }
        return false;
    }
    
    
}
