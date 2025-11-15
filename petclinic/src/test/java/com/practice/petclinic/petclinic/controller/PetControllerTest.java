package com.practice.petclinic.petclinic.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.service.OwnerService;
import com.practice.petclinic.petclinic.service.PetService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PetControllerTest {

    @InjectMocks
    private PetController petController;

    @Mock
    private PetService petService;

    @Mock
    private OwnerService ownerService;

    @Test
    public void testGetPetById() {
        Pet pet = new Pet();
        when(petService.getPetById(1L)).thenReturn(pet);
        ResponseEntity<Pet> response = petController.getPetById(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(pet, response.getBody());
    }

    @Test
    public void testAddPetToOwner() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        when(ownerService.addPetToOwner(1L, pet)).thenReturn(Optional.of(owner));
        ResponseEntity<Owner> response = petController.addPetToOwner(1L, pet);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(owner, response.getBody());
    }

    @Test
    public void testUpdatePetDetails() {
        Pet pet = new Pet();
        when(petService.updatePetDetails(1L, 1L, pet)).thenReturn(Optional.of(pet));
        ResponseEntity<Pet> response = petController.updatePetDetails(1L, 1L, pet);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(pet, response.getBody());
    }

    @Test
    public void testDeletePet() {
        when(petService.deletePet(1L, 1L)).thenReturn(true);
        ResponseEntity<String> response = petController.deletePet(1L, 1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}