package com.practice.petclinic.petclinic.service;

import com.practice.petclinic.petclinic.entity.Speciality;
import com.practice.petclinic.petclinic.repository.SpecialityRepository;
//import com.practice.petclinic.petclinic.service.SpecialityService;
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

public class SpecialityServiceTest {

    @InjectMocks
    SpecialityService specialityService;

    @Mock
    SpecialityRepository specialityRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllSpecs() {
        Speciality speciality1 = new Speciality();
        speciality1.setId(1L);
        Speciality speciality2 = new Speciality();
        speciality2.setId(2L);
        when(specialityRepository.findAll()).thenReturn(Arrays.asList(speciality1, speciality2));

        List<Speciality> result = specialityService.getAllSpecs();

        verify(specialityRepository, times(1)).findAll();
        assertEquals(2, result.size());
    }

    @Test
    public void testAddSpec() {
        Speciality speciality = new Speciality();
        speciality.setId(1L);
        when(specialityRepository.save(any(Speciality.class))).thenReturn(speciality);

        Speciality result = specialityService.addSpec(speciality);

        verify(specialityRepository, times(1)).save(any(Speciality.class));
        assertEquals(speciality, result);
    }

    @Test
    public void testUpdateSpeciality() {
        Speciality existingSpeciality = new Speciality();
        existingSpeciality.setId(1L);
        existingSpeciality.setName("Old Name");

        Speciality newSpecialityDetails = new Speciality();
        newSpecialityDetails.setName("New Name");

        when(specialityRepository.findById(1L)).thenReturn(Optional.of(existingSpeciality));
        when(specialityRepository.save(any(Speciality.class))).thenReturn(existingSpeciality);

        Optional<Speciality> result = specialityService.updateSpeciality(1L, newSpecialityDetails);

        verify(specialityRepository, times(1)).findById(1L);
        verify(specialityRepository, times(1)).save(any(Speciality.class));
        assertTrue(result.isPresent());
        assertEquals("New Name", result.get().getName());
    }

    @Test
    public void testDeleteSpeciality() {
        Speciality speciality = new Speciality();
        speciality.setId(1L);
        when(specialityRepository.findById(1L)).thenReturn(Optional.of(speciality));

        Optional<Boolean> result = specialityService.deleteSpeciality(1L);

        verify(specialityRepository, times(1)).findById(1L);
        verify(specialityRepository, times(1)).delete(any(Speciality.class));
        assertTrue(result.isPresent());
        assertTrue(result.get());
    }
}