package com.practice.petclinic.petclinic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.entity.Visit;
import com.practice.petclinic.petclinic.service.OwnerService;
import com.practice.petclinic.petclinic.service.PetService;

@RestController
@RequestMapping("/pet")
public class PetController {
	
	
	@Autowired
	private PetService petService;
	
	@Autowired
	private OwnerService ownerService ;

    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable("id") Long petId) {
    	return new ResponseEntity<Pet>(petService.getPetById(petId), HttpStatus.OK);
    }
    
    @PostMapping("/{id}/addpet")
    public ResponseEntity<Owner> addPetToOwner(@PathVariable("id") long id, @RequestBody Pet pet) {
        return ownerService.addPetToOwner(id, pet)
                           .map(owner -> new ResponseEntity<>(owner, HttpStatus.CREATED))
                           .orElse(new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }
    
    @PutMapping("/{ownerId}/updpet/{petId}")
    public ResponseEntity<Pet> updatePetDetails(@PathVariable Long ownerId, @PathVariable Long petId, @RequestBody Pet pet) {
        return petService.updatePetDetails(ownerId, petId, pet)
                         .map(updatedPet -> new ResponseEntity<>(updatedPet, HttpStatus.OK))
                         .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @DeleteMapping("/{ownerId}/delpet/{petId}")
    public ResponseEntity<String> deletePet(@PathVariable Long ownerId, @PathVariable Long petId) {
        return petService.deletePet(ownerId, petId)
                         ? new ResponseEntity<String>("Owner"+ownerId+" pet id" +petId+" Deleted",HttpStatus.OK)
                         : new ResponseEntity<String>("Owner pet not found",HttpStatus.NOT_FOUND);
    }
    
    
}
