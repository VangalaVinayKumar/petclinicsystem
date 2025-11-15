package com.practice.petclinic.petclinic.service;

import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.repository.OwnerRepository;
import com.practice.petclinic.petclinic.repository.PetRepository;
//import com.practice.petclinic.petclinic.service.PetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashSet;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class PetServiceTest {

    @InjectMocks
    PetService petService;

    @Mock
    PetRepository petRepository;

    @Mock
    OwnerRepository ownerRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetPetById() {
        Pet pet = new Pet();
        pet.setId(1L);
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        Pet result = petService.getPetById(1L);

        verify(petRepository, times(1)).findById(1L);
        assertEquals(pet, result);
    }

    @Test
    public void testUpdatePetDetails() {
        Owner owner = new Owner();
        owner.setPets(new HashSet<>());

        Pet existingPet = new Pet();
        existingPet.setId(1L);
        existingPet.setName("Old Name");
        owner.getPets().add(existingPet);

        Pet newPetDetails = new Pet();
        newPetDetails.setName("New Name");

        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));
        when(petRepository.save(any(Pet.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Pet> result = petService.updatePetDetails(1L, 1L, newPetDetails);

        verify(ownerRepository, times(1)).findById(1L);
        verify(petRepository, times(1)).save(any(Pet.class));
        assertTrue(result.isPresent());
        assertEquals("New Name", result.get().getName());
    }

    @Test
    public void testDeletePet() {
        Owner owner = new Owner();
        owner.setPets(new HashSet<>());

        Pet pet = new Pet();
        pet.setId(1L);
        owner.getPets().add(pet);

        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        boolean result = petService.deletePet(1L, 1L);

        verify(ownerRepository, times(1)).findById(1L);
        verify(petRepository, times(1)).deleteById(1L);
        assertTrue(result);
    }
}