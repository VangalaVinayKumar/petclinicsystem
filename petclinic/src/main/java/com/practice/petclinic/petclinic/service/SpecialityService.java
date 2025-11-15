package com.practice.petclinic.petclinic.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.petclinic.petclinic.entity.Speciality;
import com.practice.petclinic.petclinic.repository.SpecialityRepository;

@Service
public class SpecialityService {
	
	@Autowired
	private SpecialityRepository specialityRepository;
	
	public List<Speciality> getAllSpecs(){
		
		return specialityRepository.findAll();
	}

	public Speciality addSpec(Speciality spec) {
		
		return specialityRepository.save(spec);
	}

	public Optional<Speciality> updateSpeciality(Long id, Speciality speciality) {
        return specialityRepository.findById(id)
            .map(existingSpeciality -> {
            	existingSpeciality.setName(speciality.getName());
                return specialityRepository.save(existingSpeciality);
            });
    }

    public Optional<Boolean> deleteSpeciality(Long id) {
    	
    	return specialityRepository.findById(id)
                .map(speciality -> {
                	specialityRepository.delete(speciality);
                    return true;
                });
    }
	
	
}
