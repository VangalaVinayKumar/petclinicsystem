package com.practice.petclinic.petclinic.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.practice.petclinic.petclinic.dto.VisitDetails;
import com.practice.petclinic.petclinic.entity.Visit;
import com.practice.petclinic.petclinic.service.VisitService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class VisitControllerTest {

    @InjectMocks
    private VisitController visitController;

    @Mock
    private VisitService visitService;

    @Test
    public void testAddVisitToPet() {
        VisitDetails visitDetails = new VisitDetails();
        when(visitService.addVisitToPet(1L, 1L, visitDetails)).thenReturn(visitDetails);
        ResponseEntity<VisitDetails> response = visitController.addVisitToPet(1L, 1L, visitDetails);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(visitDetails, response.getBody());
    }

    @Test
    public void testGetPetVisits() {
        when(visitService.getPetVisits(1L, 1L)).thenReturn(Arrays.asList(new Visit()));
        ResponseEntity<List<Visit>> response = visitController.getPetVisits(1L, 1L);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }
}
