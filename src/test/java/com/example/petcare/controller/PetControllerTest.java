package com.example.petcare.controller;

import com.example.petcare.model.Pet;
import com.example.petcare.service.PetService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PetControllerTest {

    @Test
    void testConstructor() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);
        assertNotNull(controller); // covers constructor
    }

    @Test
    void testGetAllPets() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);
        when(service.getAllPets()).thenReturn(List.of(new Pet()));

        List<Pet> pets = controller.getAllPets();
        assertEquals(1, pets.size());
        verify(service).getAllPets();
    }

    @Test
    void testGetPet() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);
        Pet pet = new Pet();
        pet.setName("Tommy");
        when(service.getPetById(1L)).thenReturn(pet);

        Pet result = controller.getPet(1L);
        assertEquals("Tommy", result.getName());
        verify(service).getPetById(1L);
    }

    @Test
    void testAddPet() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);
        Pet pet = new Pet();
        pet.setName("Tommy");
        when(service.addPet(any())).thenReturn(pet);

        Pet result = controller.addPet(pet);
        assertEquals("Tommy", result.getName());
        verify(service).addPet(pet);
    }

    @Test
    void testUpdatePet() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);
        Pet pet = new Pet();
        pet.setName("New");

        when(service.updatePet(eq(1L), any())).thenReturn(pet);
        Pet result = controller.updatePet(1L, pet);

        assertEquals("New", result.getName());
        verify(service).updatePet(1L, pet);
    }

    @Test
    void testDeletePet() {
        PetService service = mock(PetService.class);
        PetController controller = new PetController(service);

        controller.deletePet(1L);
        verify(service).deletePet(1L);
    }
}
