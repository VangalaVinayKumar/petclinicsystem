package com.practice.petclinic.petclinic.service;

import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.entity.Pet;
import com.practice.petclinic.petclinic.entity.Visit;
import com.practice.petclinic.petclinic.repository.OwnerRepository;
import com.practice.petclinic.petclinic.repository.PetRepository;
import com.practice.petclinic.petclinic.repository.VisitRepository;
//import com.practice.petclinic.petclinic.service.VisitService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class VisitServiceTest {

    @InjectMocks
    VisitService visitService;

    @Mock
    OwnerRepository ownerRepository;

    @Mock
    PetRepository petRepository;

    @Mock
    VisitRepository visitRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetPetVisits() {
        Owner owner = new Owner();
        owner.setId(1L);
        Pet pet = new Pet();
        pet.setId(1L);
        Visit visit = new Visit();
        visit.setId(1L);
        pet.setVisits(new HashSet<>(Arrays.asList(visit)));
        owner.setPets(new HashSet<>(Arrays.asList(pet)));
        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        List<Visit> result = visitService.getPetVisits(1L, 1L);

        verify(ownerRepository, times(1)).findById(1L);
        assertEquals(1, result.size());
    }

    @Test
    public void testAddVisitToPet() {
        Owner owner = new Owner();
        owner.setId(1L);
        Pet pet = new Pet();
        pet.setId(1L);
        owner.setPets(new HashSet<>(Arrays.asList(pet)));
        VisitDetails visitDetails = new VisitDetails();
        visitDetails.setDate(new java.sql.Date(new java.util.Date().getTime()));
        visitDetails.setDescription("Test Description");
        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        VisitDetails result = visitService.addVisitToPet(1L, 1L, visitDetails);

        verify(ownerRepository, times(1)).findById(1L);
        verify(visitRepository, times(1)).save(any(Visit.class));
        assertEquals(visitDetails.getDate(), result.getDate());
        assertEquals(visitDetails.getDescription(), result.getDescription());
    }
}