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

import com.practice.petclinic.petclinic.entity.Veterinarian;
import com.practice.petclinic.petclinic.service.VeterinarianService;


@RestController
@RequestMapping("/vets")
public class VeterinarianController {
	
	@Autowired
	private VeterinarianService veterinarianService;
	
	@GetMapping("/all")
	public ResponseEntity<List<Veterinarian>> getAllVets()
	{
		return new ResponseEntity<>(veterinarianService.getAllVets(),HttpStatus.OK);
		
	}
	
	@PostMapping("/addvet")
	public ResponseEntity<Veterinarian> addVet(@RequestBody Veterinarian vet)
	{
		return new ResponseEntity<Veterinarian>(veterinarianService.addVet(vet),HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<Veterinarian> updateVeterinarian(@PathVariable("id") Long id, @RequestBody Veterinarian veterinarian) {
        return veterinarianService.updateVeterinarian(id, veterinarian)
        		.map(updatedOwner -> new ResponseEntity<>(updatedOwner, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVeterinarian(@PathVariable Long id) {
    	 return veterinarianService.deleteVeterinarian(id)
                 .map(isDeleted -> new ResponseEntity<>("veterinarian "+id+" deleted", HttpStatus.OK))
                 .orElse(new ResponseEntity<>("veterinari "+id+" not found", HttpStatus.NOT_FOUND));
   
    }

}
