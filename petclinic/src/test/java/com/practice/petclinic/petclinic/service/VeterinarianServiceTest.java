package com.practice.petclinic.petclinic.service;

import com.practice.petclinic.petclinic.entity.Veterinarian;
import com.practice.petclinic.petclinic.repository.VeterinarianRepository;
//import com.practice.petclinic.petclinic.service.VeterinarianService;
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

public class VeterinarianServiceTest {

    @InjectMocks
    VeterinarianService veterinarianService;

    @Mock
    VeterinarianRepository veterinarianRepository;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllVets() {
        Veterinarian vet1 = new Veterinarian();
        vet1.setId(1L);
        Veterinarian vet2 = new Veterinarian();
        vet2.setId(2L);
        when(veterinarianRepository.findAll()).thenReturn(Arrays.asList(vet1, vet2));

        List<Veterinarian> result = veterinarianService.getAllVets();

        verify(veterinarianRepository, times(1)).findAll();
        assertEquals(2, result.size());
    }

    @Test
    public void testAddVet() {
        Veterinarian vet = new Veterinarian();
        vet.setId(1L);
        when(veterinarianRepository.save(any(Veterinarian.class))).thenReturn(vet);

        Veterinarian result = veterinarianService.addVet(vet);

        verify(veterinarianRepository, times(1)).save(any(Veterinarian.class));
        assertEquals(vet, result);
    }

    @Test
    public void testUpdateVeterinarian() {
        Veterinarian existingVet = new Veterinarian();
        existingVet.setId(1L);
        existingVet.setFirstName("Old Name");

        Veterinarian newVetDetails = new Veterinarian();
        newVetDetails.setFirstName("New Name");

        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(existingVet));
        when(veterinarianRepository.save(any(Veterinarian.class))).thenReturn(existingVet);

        Optional<Veterinarian> result = veterinarianService.updateVeterinarian(1L, newVetDetails);

        verify(veterinarianRepository, times(1)).findById(1L);
        verify(veterinarianRepository, times(1)).save(any(Veterinarian.class));
        assertTrue(result.isPresent());
        assertEquals("New Name", result.get().getFirstName());
    }

    @Test
    public void testDeleteVeterinarian() {
        Veterinarian vet = new Veterinarian();
        vet.setId(1L);
        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(vet));

        Optional<Boolean> result = veterinarianService.deleteVeterinarian(1L);

        verify(veterinarianRepository, times(1)).findById(1L);
        verify(veterinarianRepository, times(1)).delete(any(Veterinarian.class));
        assertTrue(result.isPresent());
        assertTrue(result.get());
    }
}