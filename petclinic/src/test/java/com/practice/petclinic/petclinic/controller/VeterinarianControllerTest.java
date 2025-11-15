package com.practice.petclinic.petclinic.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.practice.petclinic.petclinic.entity.Veterinarian;
import com.practice.petclinic.petclinic.service.VeterinarianService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class VeterinarianControllerTest {

    @InjectMocks
    private VeterinarianController veterinarianController;

    @Mock
    private VeterinarianService veterinarianService;

    @Test
    public void testGetAllVets() {
        when(veterinarianService.getAllVets()).thenReturn(Arrays.asList(new Veterinarian()));
        ResponseEntity<List<Veterinarian>> response = veterinarianController.getAllVets();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void testAddVet() {
        Veterinarian vet = new Veterinarian();
        when(veterinarianService.addVet(vet)).thenReturn(vet);
        ResponseEntity<Veterinarian> response = veterinarianController.addVet(vet);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(vet, response.getBody());
    }

    @Test
    public void testUpdateVeterinarian() {
        Veterinarian vet = new Veterinarian();
        when(veterinarianService.updateVeterinarian(1L, vet)).thenReturn(Optional.of(vet));
        ResponseEntity<Veterinarian> response = veterinarianController.updateVeterinarian(1L, vet);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(vet, response.getBody());
    }

    @Test
    public void testDeleteVeterinarian() {
        when(veterinarianService.deleteVeterinarian(1L)).thenReturn(Optional.of(true));
        ResponseEntity<String> response = veterinarianController.deleteVeterinarian(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("veterinarian 1 deleted", response.getBody());
    }
}