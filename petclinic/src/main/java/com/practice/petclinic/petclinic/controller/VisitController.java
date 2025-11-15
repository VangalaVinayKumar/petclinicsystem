package com.practice.petclinic.petclinic.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Visit;
import com.practice.petclinic.petclinic.service.VisitService;

@RestController
@RequestMapping("/visits")
public class VisitController {
	
	@Autowired
    private VisitService visitService;

    
    @PostMapping("/{ownerId}/pets/{petId}/addvisit")
    public ResponseEntity<VisitDetails> addVisitToPet(@PathVariable Long ownerId, @PathVariable Long petId, @RequestBody VisitDetails visitDetails) {
        VisitDetails newVisitDetails = visitService.addVisitToPet(ownerId, petId, visitDetails);
        if (newVisitDetails != null) {
            return new ResponseEntity<>(newVisitDetails, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    
    @GetMapping("/{ownerId}/pets/{petId}/visits")
    public ResponseEntity<List<Visit>> getPetVisits(@PathVariable Long ownerId, @PathVariable Long petId) {
        List<Visit> visits = visitService.getPetVisits(ownerId, petId);
        if (visits != null) {
            return new ResponseEntity<>(visits, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}