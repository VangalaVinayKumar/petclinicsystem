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
public class VisitService {
	
	
	@Autowired
	private OwnerRepository ownerRepository;
	
	@Autowired
	private PetRepository petRepository;
	
	@Autowired
	private VisitRepository visitRepository;
	
	
	public List<Visit> getPetVisits(Long ownerId, Long petId) {
        Optional<Owner> ownerOptional = ownerRepository.findById(ownerId);
        if (ownerOptional.isPresent()) {
            Owner owner = ownerOptional.get();
            Optional<Pet> petOptional = owner.getPets().stream().filter(pet -> pet.getId().equals(petId)).findFirst();
            if (petOptional.isPresent()) {
                Pet pet = petOptional.get();
                return new ArrayList<>(pet.getVisits());
            }
        }
        return null;
    }
	
	public VisitDetails addVisitToPet(Long ownerId, Long petId, VisitDetails visitDetails) {
        return ownerRepository.findById(ownerId)
            .flatMap(owner -> owner.getPets().stream()
                .filter(pet -> pet.getId().equals(petId))
                .findFirst()
                .map(pet -> {
                    Visit visit = new Visit();
                    visit.setDate(visitDetails.getDate());
                    visit.setDescription(visitDetails.getDescription());
                    pet.getVisits().add(visit);
                    visit.setPet(pet);
                    visitRepository.save(visit);
                    
                    return new VisitDetails(visit.getDate(), visit.getDescription());
                })
            )
            .orElse(null);
    }

}
