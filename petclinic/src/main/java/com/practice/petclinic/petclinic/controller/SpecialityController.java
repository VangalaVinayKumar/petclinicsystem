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

import com.practice.petclinic.petclinic.entity.Speciality;
import com.practice.petclinic.petclinic.entity.Veterinarian;
import com.practice.petclinic.petclinic.service.SpecialityService;
import com.practice.petclinic.petclinic.service.VeterinarianService;


@RestController
@RequestMapping("/spec")
public class SpecialityController {
	
	@Autowired
	private SpecialityService specialityService;
	
	@GetMapping("/all")
	public ResponseEntity<List<Speciality>> getAllSpecs()
	{
		return new ResponseEntity<>(specialityService.getAllSpecs(),HttpStatus.OK);
		
	}
	
	@PostMapping("/addspec")
	public ResponseEntity<Speciality> addSpec(@RequestBody Speciality speciality)
	{
		return new ResponseEntity<Speciality>(specialityService.addSpec(speciality),HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<Speciality> updateSpeciality(@PathVariable("id") Long id, @RequestBody Speciality speciality) {
        return specialityService.updateSpeciality(id, speciality)
        		.map(updatedOwner -> new ResponseEntity<>(updatedOwner, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSpeciality(@PathVariable Long id) {
    	 return specialityService.deleteSpeciality(id)
                 .map(isDeleted -> new ResponseEntity<>("Speciality "+id+" deleted", HttpStatus.OK))
                 .orElse(new ResponseEntity<>("Speciality "+id+" not found", HttpStatus.NOT_FOUND));
   
    }

}