
package com.example.petcare.controller;

import com.example.petcare.model.Pet;
import com.example.petcare.service.PetService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;


import java.util.List;

@RestController
@RequestMapping("/pets")
@CrossOrigin(origins = "http://localhost:3000")
public class PetController {
    private final PetService service;


    public PetController(PetService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pet> getAllPets() { return service.getAllPets(); }

    @GetMapping("/{id}")
    public Pet getPet(@PathVariable Long id) { return service.getPetById(id); }

    @PostMapping
    public Pet addPet(@RequestBody Pet pet) { return service.addPet(pet); }

    @PutMapping("/{id}")
    public Pet updatePet(@PathVariable Long id, @RequestBody Pet pet) {
        return service.updatePet(id, pet);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        service.deletePet(id); // returns void
        return ResponseEntity.noContent().build(); // 204 No Content
    }



}
