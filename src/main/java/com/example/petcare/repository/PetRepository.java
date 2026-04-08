//package com.example.petcare.repository;
//
//public class PetRepository {
//}

package com.example.petcare.repository;

import com.example.petcare.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
