package com.practice.petclinic.petclinic.controller;

import com.practice.petclinic.petclinic.dto.OwnerDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.service.OwnerService;
//import com.practice.petclinic.petclinic.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

//    @Autowired
//    private PetService petService;

    @GetMapping("/all")
    public ResponseEntity<List<Owner>> getAllOwners() {
    	List<Owner> owners = ownerService.getAllOwners();
        if (owners.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(owners, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Owner> getOwnerById(@PathVariable("id") long id) {
    	return ownerService.getOwnerById(id)
                .map(owner -> new ResponseEntity<>(owner, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/findbylastname")
    public List<Owner> findOwnersByLastName(@RequestParam String lastName) {
        return ownerService.findOwnersByLastName(lastName);
    }
    
    @GetMapping("/{id}/ownerdetails")
    public ResponseEntity<OwnerDetails> getOwnerDetail(@PathVariable("id") long id){
    	
    	return ownerService.getOwnerDetailsById(id)
                .map(ownerDetails -> new ResponseEntity<>(ownerDetails, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/add")
    public ResponseEntity<Owner> createOwner(@RequestBody Owner owner) {
        return new ResponseEntity<Owner>(ownerService.createOwner(owner),HttpStatus.CREATED);
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<Owner> updateOwner(@PathVariable("id") Long id, @RequestBody Owner owner) {
    	return ownerService.updateOwner(id, owner)
                .map(updatedOwner -> new ResponseEntity<>(updatedOwner, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOwner(@PathVariable("id") Long id) {
        return ownerService.deleteOwner(id)
                .map(isDeleted -> new ResponseEntity<>("Owner "+id+" deleted", HttpStatus.OK))
                .orElse(new ResponseEntity<>("Owner "+id+" not found", HttpStatus.NOT_FOUND));
    }
    
    
    
    
    
    
}
