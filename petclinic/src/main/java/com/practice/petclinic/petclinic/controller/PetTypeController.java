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

import com.practice.petclinic.petclinic.entity.PetType;
import com.practice.petclinic.petclinic.service.PetTypeService;

@RestController
@RequestMapping("/pettypes")
public class PetTypeController {

	@Autowired
    private PetTypeService petTypeService;

    @GetMapping("/all")
    public List<PetType> getAllPetTypes() {
        return petTypeService.getAllPetTypes();
    }

    @PostMapping("/addpettype")
    public ResponseEntity<PetType> addPetType(@RequestBody PetType petType) {
        return petTypeService.addPetType(petType)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetType> updatePetType(@PathVariable("id") Long id, @RequestBody PetType petType) {
        return petTypeService.updatePetType(id, petType)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePetType(@PathVariable("id") Long id) {
        return petTypeService.deletePetType(id)
        		.map(isDeleted -> new ResponseEntity<>("Pet Type "+id+" deleted", HttpStatus.OK))
                .orElse(new ResponseEntity<>("Pet Type "+id+" not found", HttpStatus.NOT_FOUND));
    }
}