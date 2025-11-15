package com.practice.petclinic.petclinic.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.practice.petclinic.petclinic.entity.PetType;
import com.practice.petclinic.petclinic.service.PetTypeService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PetTypeControllerTest {

    @InjectMocks
    private PetTypeController petTypeController;

    @Mock
    private PetTypeService petTypeService;

    @Test
    public void testGetAllPetTypes() {
        when(petTypeService.getAllPetTypes()).thenReturn(Arrays.asList(new PetType()));
        List<PetType> petTypes = petTypeController.getAllPetTypes();
        assertEquals(1, petTypes.size());
    }

    @Test
    public void testAddPetType() {
        PetType petType = new PetType();
        when(petTypeService.addPetType(petType)).thenReturn(Optional.of(petType));
        ResponseEntity<PetType> response = petTypeController.addPetType(petType);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(petType, response.getBody());
    }

    @Test
    public void testUpdatePetType() {
        PetType petType = new PetType();
        when(petTypeService.updatePetType(1L, petType)).thenReturn(Optional.of(petType));
        ResponseEntity<PetType> response = petTypeController.updatePetType(1L, petType);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(petType, response.getBody());
    }

    @Test
    public void testDeletePetType() {
        when(petTypeService.deletePetType(1L)).thenReturn(Optional.of(true));
        ResponseEntity<String> response = petTypeController.deletePetType(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Pet Type 1 deleted", response.getBody());
    }
}