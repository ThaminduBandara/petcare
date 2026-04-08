package com.example.petcare.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String name;
    private String breed;
    private double height;
    private double weight;
    private LocalDate birthDate;

    public Pet() {}

    public Pet(Long id, String type, String name, String breed, double height, double weight, LocalDate birthDate) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.breed = breed;
        this.height = height;
        this.weight = weight;
        this.birthDate = birthDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
}

//
//package com.example.petcare.model;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Pet {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String type;     // Cat or Dog
//    private String name;
//    private String breed;
//    private double height;
//    private double weight;
////    private String birthDate;
//    private LocalDate birthDate;
//}

