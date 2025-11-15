package com.practice.petclinic.petclinic.service;


import com.practice.petclinic.petclinic.dto.OwnerDetails;
import com.practice.petclinic.petclinic.dto.PetDetails;
import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.repository.OwnerRepository;
import com.practice.petclinic.petclinic.repository.PetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;
    
    @Autowired
    private PetRepository petRepository;

    public List<Owner> getAllOwners() {
    	return ownerRepository.findAll().stream().collect(Collectors.toList());
    }

    public Optional<Owner> getOwnerById(Long id) {
        return ownerRepository.findById(id);
    }

    public Owner createOwner(Owner owner) {
        return ownerRepository.save(owner);
    }
    
    public List<Owner> findOwnersByLastName(String lastName) {
        return ownerRepository.findByLastName(lastName);
    }
    
    
    public Optional<OwnerDetails> getOwnerDetailsById(Long id) {
        return ownerRepository.findById(id).map(owner -> {
            OwnerDetails details = new OwnerDetails();
            details.setName(owner.getFirstName() + " " + owner.getLastName());
            details.setAddress(owner.getAddress());
            details.setMobileNumber(owner.getTelephone());

            List<PetDetails> petDetails = owner.getPets().stream().map(pet -> {
                PetDetails pd = new PetDetails();
                pd.setName(pet.getName());
                pd.setDateOfBirth(pet.getBirthDate());
                pd.setType(pet.getType().getName());

                List<VisitDetails> visitDetails = pet.getVisits().stream().map(visit -> {
                    VisitDetails vd = new VisitDetails();
                    vd.setDate(visit.getDate());
                    vd.setDescription(visit.getDescription());
                    return vd;
                }).collect(Collectors.toList());

                pd.setVisits(visitDetails);
                return pd;
            }).collect(Collectors.toList());

            details.setPets(petDetails);
            return details;
        });
    }
    
    public Optional<Owner> updateOwner(Long id, Owner ownerDetails) {
    	
    	return ownerRepository.findById(id)
                .map(existingOwner -> {
                	//existingOwner.setId(ownerDetails.getId());
                	existingOwner.setFirstName(ownerDetails.getFirstName());
                	existingOwner.setLastName(ownerDetails.getLastName());
                	existingOwner.setAddress(ownerDetails.getAddress());
                	existingOwner.setCity(ownerDetails.getCity());
                	existingOwner.setTelephone(ownerDetails.getTelephone());
                    return ownerRepository.save(existingOwner);
                });

    }

    
    public Optional<Boolean> deleteOwner(Long id) {
        return ownerRepository.findById(id)
                .map(owner -> {
                    ownerRepository.delete(owner);
                    return true;
                });
    }
    
    
    public Optional<Owner> addPetToOwner(Long ownerId, Pet pet) {
        return ownerRepository.findById(ownerId)
                              .map(owner -> {
                            	  owner.getPets().add(pet);
                                  pet.setOwner(owner);
                                  
                                  return ownerRepository.save(owner);
                              });
    }

}