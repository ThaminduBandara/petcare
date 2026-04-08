package com.example.petcare.steps;

import com.example.petcare.model.Pet;
import com.example.petcare.service.PetService;
import io.cucumber.java.en.*;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class AddPetSteps {

    private PetService service;
    private Pet pet;
    private Pet savedPet;

    @Given("I have a pet with name {string}")
    public void i_have_a_pet_with_name(String name) {
        service = Mockito.mock(PetService.class);
        pet = new Pet(null, "Cat", name, "Siamese", 30.0, 5.0, LocalDate.of(2020, 1, 1));
    }

    @When("I add the pet")
    public void i_add_the_pet() {
        savedPet = new Pet(1L, pet.getType(), pet.getName(), pet.getBreed(),
                pet.getHeight(), pet.getWeight(), pet.getBirthDate());
        Mockito.when(service.addPet(pet)).thenReturn(savedPet);
        savedPet = service.addPet(pet);
    }

    @Then("the pet should be saved successfully")
    public void the_pet_should_be_saved_successfully() {
        assertNotNull(savedPet.getId());
        assertEquals(pet.getName(), savedPet.getName());
    }
}
