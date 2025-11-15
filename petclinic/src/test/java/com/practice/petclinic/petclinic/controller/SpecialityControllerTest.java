package com.practice.petclinic.petclinic.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.practice.petclinic.petclinic.entity.Speciality;
import com.practice.petclinic.petclinic.service.SpecialityService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class SpecialityControllerTest {

    @InjectMocks
    private SpecialityController specialityController;

    @Mock
    private SpecialityService specialityService;

    @Test
    public void testGetAllSpecs() {
        when(specialityService.getAllSpecs()).thenReturn(Arrays.asList(new Speciality()));
        ResponseEntity<List<Speciality>> response = specialityController.getAllSpecs();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void testAddSpec() {
        Speciality speciality = new Speciality();
        when(specialityService.addSpec(speciality)).thenReturn(speciality);
        ResponseEntity<Speciality> response = specialityController.addSpec(speciality);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(speciality, response.getBody());
    }

    @Test
    public void testUpdateSpeciality() {
        Speciality speciality = new Speciality();
        when(specialityService.updateSpeciality(1L, speciality)).thenReturn(Optional.of(speciality));
        ResponseEntity<Speciality> response = specialityController.updateSpeciality(1L, speciality);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(speciality, response.getBody());
    }

    @Test
    public void testDeleteSpeciality() {
        when(specialityService.deleteSpeciality(1L)).thenReturn(Optional.of(true));
        ResponseEntity<String> response = specialityController.deleteSpeciality(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Speciality 1 deleted", response.getBody());
    }
}