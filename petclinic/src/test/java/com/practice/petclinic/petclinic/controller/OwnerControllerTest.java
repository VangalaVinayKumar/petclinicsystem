package com.practice.petclinic.petclinic.controller;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import com.practice.petclinic.petclinic.dto.OwnerDetails;
import com.practice.petclinic.petclinic.entity.Owner;
import com.practice.petclinic.petclinic.service.OwnerService;

import ch.qos.logback.core.status.Status;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
//@WebMvcTest(OwnerController.class)
public class OwnerControllerTest {

	//private MockMvc mockMvc;
	
    @InjectMocks
    private OwnerController ownerController;

    @Mock
    private OwnerService ownerService;
    
//    @BeforeEach
//    public void setUp() {
//    	MockitoAnnotations.openMocks(mockMvc);
//    	
//    }
//    
//    @Test 
//    public void testGetAllOwnersByMvc() {
//    	mockMvc.perform(get("/owners/all"))
//    	.andExpect(status().isOk());
//    	
//    }

    @Test
    public void testGetAllOwners() {
        when(ownerService.getAllOwners()).thenReturn(Arrays.asList(new Owner()));
        ResponseEntity<List<Owner>> response = ownerController.getAllOwners();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    public void testGetOwnerById() {
        when(ownerService.getOwnerById(1L)).thenReturn(Optional.of(new Owner()));
        ResponseEntity<Owner> response = ownerController.getOwnerById(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testFindOwnersByLastName() {
        when(ownerService.findOwnersByLastName("Doe")).thenReturn(Arrays.asList(new Owner()));
        List<Owner> owners = ownerController.findOwnersByLastName("Doe");
        assertEquals(1, owners.size());
    }

    @Test
    public void testGetOwnerDetail() {
        when(ownerService.getOwnerDetailsById(1L)).thenReturn(Optional.of(new OwnerDetails()));
        ResponseEntity<OwnerDetails> response = ownerController.getOwnerDetail(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testCreateOwner() {
        Owner owner = new Owner();
        when(ownerService.createOwner(owner)).thenReturn(owner);
        ResponseEntity<Owner> response = ownerController.createOwner(owner);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    public void testUpdateOwner() {
        Owner owner = new Owner();
        when(ownerService.updateOwner(1L, owner)).thenReturn(Optional.of(owner));
        ResponseEntity<Owner> response = ownerController.updateOwner(1L, owner);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testDeleteOwner() {
        when(ownerService.deleteOwner(1L)).thenReturn(Optional.of(true));
        ResponseEntity<String> response = ownerController.deleteOwner(1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}