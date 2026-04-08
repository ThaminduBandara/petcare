package com.example.petcare.service;

import com.example.petcare.model.Pet;
import com.example.petcare.repository.PetRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class PetService {
    private final PetRepository repo;

    public PetService(PetRepository repo) {
        this.repo = repo;
    }



    // Sanitize input to remove SQL-like characters
    private String sanitize(String input) {
        if (input == null) return null;

        return input.replaceAll("('|\"|;|--)", "");
    }

    // Escape HTML to prevent XSS
    private String escapeHtml(String input) {
        if (input == null) return null;
        return input.replace("<", "&lt;").replace(">", "&gt;");
    }

//REFACTOR
public Pet addPet(Pet pet) {
    if (pet.getName() == null || pet.getName().trim().isEmpty()) {
        throw new IllegalArgumentException("Pet name cannot be empty");
    }
    String sanitized = sanitize(pet.getName());

    // Escape HTML to prevent XSS
    pet.setName(escapeHtml(sanitized));

    return repo.save(pet);
}

// RED
//    public Pet addPet(Pet pet) {
//        return repo.save(pet);
//    }

// GREEN
//    public Pet addPet(Pet pet) {
//        if (pet.getName() == null || pet.getName().trim().isEmpty()) {
//            throw new IllegalArgumentException("Pet name cannot be empty");
//        }
//        return repo.save(pet);
//    }



    public List<Pet> getAllPets() { return repo.findAll(); }

    public Pet getPetById(Long id) { return repo.findById(id).orElse(null); }

    public Pet updatePet(Long id, Pet pet) {
        return repo.findById(id).map(existing -> {
            existing.setType(pet.getType());
            existing.setName(escapeHtml(sanitize(pet.getName())));
            existing.setBreed(escapeHtml(sanitize(pet.getBreed())));
            existing.setHeight(pet.getHeight());
            existing.setWeight(pet.getWeight());
            existing.setBirthDate(pet.getBirthDate());
            return repo.save(existing);
        }).orElse(null);
    }

    public void deletePet(Long id) { repo.deleteById(id); }

}

