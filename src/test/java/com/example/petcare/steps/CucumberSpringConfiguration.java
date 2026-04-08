package com.example.petcare.steps;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.petcare.PetcareApplication;

@CucumberContextConfiguration
@SpringBootTest(classes = PetcareApplication.class)
public class CucumberSpringConfiguration {
}
