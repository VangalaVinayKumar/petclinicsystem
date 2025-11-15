package com.practice.petclinic.petclinic.service;

import com.practice.petclinic.petclinic.entity.PetType;
import com.practice.petclinic.petclinic.repository.PetTypeRepository;
//import com.practice.petclinic.petclinic.service.PetTypeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PetTypeServiceTest {

    @InjectMocks
    PetTypeService petTypeService;

    @Mock
    PetTypeRepository petTypeRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllPetTypes() {
        PetType petType1 = new PetType();
        petType1.setId(1L);
        PetType petType2 = new PetType();
        petType2.setId(2L);
        when(petTypeRepository.findAll()).thenReturn(Arrays.asList(petType1, petType2));

        List<PetType> result = petTypeService.getAllPetTypes();

        verify(petTypeRepository, times(1)).findAll();
        assertEquals(2, result.size());
    }

    @Test
    public void testAddPetType() {
        PetType petType = new PetType();
        petType.setId(1L);
        when(petTypeRepository.save(any(PetType.class))).thenReturn(petType);

        Optional<PetType> result = petTypeService.addPetType(petType);

        verify(petTypeRepository, times(1)).save(any(PetType.class));
        assertTrue(result.isPresent());
        assertEquals(petType, result.get());
    }

    @Test
    public void testUpdatePetType() {
        PetType existingPetType = new PetType();
        existingPetType.setId(1L);
        existingPetType.setName("Old Name");

        PetType newPetTypeDetails = new PetType();
        newPetTypeDetails.setName("New Name");

        when(petTypeRepository.findById(1L)).thenReturn(Optional.of(existingPetType));
        when(petTypeRepository.save(any(PetType.class))).thenReturn(existingPetType);

        Optional<PetType> result = petTypeService.updatePetType(1L, newPetTypeDetails);

        verify(petTypeRepository, times(1)).findById(1L);
        verify(petTypeRepository, times(1)).save(any(PetType.class));
        assertTrue(result.isPresent());
        assertEquals("New Name", result.get().getName());
    }

    @Test
    public void testDeletePetType() {
        PetType petType = new PetType();
        petType.setId(1L);
        when(petTypeRepository.findById(1L)).thenReturn(Optional.of(petType));

        Optional<Boolean> result = petTypeService.deletePetType(1L);

        verify(petTypeRepository, times(1)).findById(1L);
        verify(petTypeRepository, times(1)).delete(any(PetType.class));
        assertTrue(result.isPresent());
        assertTrue(result.get());
    }
}