package com.practice.petclinic.petclinic.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.petclinic.petclinic.entity.Veterinarian;
import com.practice.petclinic.petclinic.repository.VeterinarianRepository;

@Service
public class VeterinarianService {
	
	@Autowired
	private VeterinarianRepository veterinarianRepository;
	
	public List<Veterinarian> getAllVets(){
		
		return veterinarianRepository.findAll();
	}

	public Veterinarian addVet(Veterinarian vet) {
		
		return veterinarianRepository.save(vet);
	}

	public Optional<Veterinarian> updateVeterinarian(Long id, Veterinarian veterinarian) {
        return veterinarianRepository.findById(id)
            .map(existingVeterinarian -> {
                existingVeterinarian.setFirstName(veterinarian.getFirstName());
                existingVeterinarian.setLastName(veterinarian.getLastName());
                existingVeterinarian.setSpecialties(veterinarian.getSpecialties());
                return veterinarianRepository.save(existingVeterinarian);
            });
    }

    public Optional<Boolean> deleteVeterinarian(Long id) {
       // veterinarianRepository.deleteById(id);
    	
    	return veterinarianRepository.findById(id)
                .map(Veterinarian -> {
                	veterinarianRepository.delete(Veterinarian);
                    return true;
                });
    }
	
	
}
