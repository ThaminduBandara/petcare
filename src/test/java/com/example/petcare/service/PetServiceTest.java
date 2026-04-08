package com.example.petcare.service;

import com.example.petcare.model.Pet;
import com.example.petcare.repository.PetRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PetServiceTest {

    @Mock
    private PetRepository repo;

    @InjectMocks
    private PetService service;


    @Test
    public void addPet_shouldThrowErrorIfNameEmptyOrNull_refactor() {
        Pet petEmpty = new Pet(null, "Dog", "   ", "Beagle", 40.0, 15.0, LocalDate.of(2020, 1, 1));
        Pet petNull = new Pet(null, "Dog", null, "Beagle", 40.0, 15.0, LocalDate.of(2020, 1, 1));

        assertThrows(IllegalArgumentException.class, () -> service.addPet(petEmpty));
        assertThrows(IllegalArgumentException.class, () -> service.addPet(petNull));
    }





//    @Test
//    public void addPet_shouldThrowErrorIfNameNull_green() {
//        Pet pet = new Pet(null, "Dog", null, "Beagle", 40.0, 15.0, LocalDate.of(2020, 1, 1));
//
//        assertThrows(IllegalArgumentException.class, () -> service.addPet(pet));
//    }
//

//    @Test
//    public void addPet_shouldThrowErrorIfNameEmpty_red() {
//        Pet pet = new Pet(null, "Dog", "", "Beagle", 40.0, 15.0, LocalDate.of(2020, 1, 1));
//
//        assertThrows(IllegalArgumentException.class, () -> service.addPet(pet));
//    }



    @Test
    public void addPet_shouldReturnSavedPet() {

//        create new pet and expected saved pet
        Pet pet = new Pet(null, "Cat", "Fluffy", "Siamese", 30.0, 5.0, LocalDate.of(2020, 1, 1));
        Pet savedPet = new Pet(1L, "Cat", "Fluffy", "Siamese", 30.0, 5.0, LocalDate.of(2020, 1, 1));
        when(repo.save(pet)).thenReturn(savedPet);

//        add the pet
        Pet result = service.addPet(pet);

//        check result
        assertNotNull(result.getId());
        assertEquals("Fluffy", result.getName());

//        Verify repo.save was called
        verify(repo).save(pet);
    }
}



//package com.example.petcare.service;
//
//import com.example.petcare.model.Pet;
//import com.example.petcare.repository.PetRepository;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentCaptor;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class PetServiceTest {
//
//    @Test
//    void testConstructor() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//        assertNotNull(service); // covers constructor
//    }
//
//    @Test
//    void testAddPet() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//        Pet pet = new Pet();
//        pet.setName("Tommy");
//
//        when(repo.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
//        Pet result = service.addPet(pet);
//
//        assertEquals("Tommy", result.getName());
//        verify(repo).save(pet);
//    }
//
//    @Test
//    void testGetAllPets() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//
//        when(repo.findAll()).thenReturn(List.of(new Pet()));
//        List<Pet> pets = service.getAllPets();
//
//        assertEquals(1, pets.size());
//        verify(repo).findAll();
//    }
//
//    @Test
//    void testGetPetById() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//        Pet pet = new Pet();
//        pet.setName("Tommy");
//
//        when(repo.findById(1L)).thenReturn(Optional.of(pet));
//        Pet result = service.getPetById(1L);
//
//        assertEquals("Tommy", result.getName());
//        verify(repo).findById(1L);
//    }
//
//    @Test
//    void testUpdatePet() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//
//        Pet existing = new Pet();
//        existing.setName("Old");
//
//        Pet update = new Pet();
//        update.setName("New");
//
//        when(repo.findById(1L)).thenReturn(Optional.of(existing));
//        when(repo.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
//
//        Pet result = service.updatePet(1L, update);
//        assertEquals("New", result.getName());
//        verify(repo).save(existing);
//    }
//
//    @Test
//    void testDeletePet() {
//        PetRepository repo = mock(PetRepository.class);
//        PetService service = new PetService(repo);
//
//        service.deletePet(1L);
//        verify(repo).deleteById(1L);
//    }
//}



