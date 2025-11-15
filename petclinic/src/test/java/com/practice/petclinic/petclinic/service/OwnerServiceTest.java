package com.practice.petclinic.petclinic.service;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.repository.OwnerRepository;
//import com.practice.petclinic.petclinic.service.OwnerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class OwnerServiceTest {

    @InjectMocks
    OwnerService ownerService;

    @Mock
    OwnerRepository ownerRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetOwnerById() {
        Owner owner = new Owner();
        owner.setId(1L);
        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        Optional<Owner> result = ownerService.getOwnerById(1L);

        verify(ownerRepository, times(1)).findById(1L);
        assertEquals(owner.getId(), result.get().getId());
    }

    @Test
    public void testGetAllOwners() {
        Owner owner1 = new Owner();
        Owner owner2 = new Owner();
        when(ownerRepository.findAll()).thenReturn(Arrays.asList(owner1, owner2));

        List<Owner> result = ownerService.getAllOwners();

        verify(ownerRepository, times(1)).findAll();
        assertEquals(2, result.size());
    }

    @Test
    public void testCreateOwner() {
        Owner owner = new Owner();
        when(ownerRepository.save(any(Owner.class))).thenReturn(owner);

        Owner result = ownerService.createOwner(owner);

        verify(ownerRepository, times(1)).save(owner);
        assertEquals(owner, result);
    }
    
    @Test
    public void testFindOwnersByLastName() {
        Owner owner = new Owner();
        owner.setLastName("Doe");
        when(ownerRepository.findByLastName("Doe")).thenReturn(Arrays.asList(owner));

        List<Owner> result = ownerService.findOwnersByLastName("Doe");

        verify(ownerRepository, times(1)).findByLastName("Doe");
        assertEquals(1, result.size());
        assertEquals("Doe", result.get(0).getLastName());
    }
    
    @Test
    public void testUpdateOwner() {
        Owner existingOwner = new Owner();
        existingOwner.setId(1L);
        existingOwner.setFirstName("John");
        existingOwner.setLastName("Doe");

        Owner newOwnerDetails = new Owner();
        newOwnerDetails.setFirstName("Jane");
        newOwnerDetails.setLastName("Doe");

        when(ownerRepository.findById(1L)).thenReturn(Optional.of(existingOwner));
        when(ownerRepository.save(any(Owner.class))).thenReturn(newOwnerDetails);

        Optional<Owner> result = ownerService.updateOwner(1L, newOwnerDetails);

        verify(ownerRepository, times(1)).findById(1L);
        verify(ownerRepository, times(1)).save(any(Owner.class));
        assertTrue(result.isPresent());
        assertEquals("Jane", result.get().getFirstName());
    }
    
    @Test
    public void testDeleteOwner() {
        Owner owner = new Owner();
        owner.setId(1L);
        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        Optional<Boolean> result = ownerService.deleteOwner(1L);

        verify(ownerRepository, times(1)).findById(1L);
        verify(ownerRepository, times(1)).delete(owner);
        assertTrue(result.isPresent());
        assertTrue(result.get());
    }
    
    @Test
    public void testAddPetToOwner() {
        Owner owner = new Owner();
        owner.setId(1L);
        owner.setPets(new HashSet<>()); // Initialize the set of pets

        Pet pet = new Pet();
        pet.setId(1L);

        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));
        when(ownerRepository.save(any(Owner.class))).thenReturn(owner);

        Optional<Owner> result = ownerService.addPetToOwner(1L, pet);

        verify(ownerRepository, times(1)).findById(1L);
        verify(ownerRepository, times(1)).save(any(Owner.class));
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getPets().size());
    }
    
}