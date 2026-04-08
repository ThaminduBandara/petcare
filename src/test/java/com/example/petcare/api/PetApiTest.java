package com.example.petcare.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;
import java.util.UUID;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetApiTest {




    private static String uniquePetName;
    private static Integer petId;

    @BeforeAll
    public static void setup() {

        RestAssured.baseURI = "http://localhost:9090";
        uniquePetName = "Tommy_" + UUID.randomUUID();
    }
    @Test
    @Order(1)
    public void testAddPet() {
// Request payload
        String petJson = """
            {
                "name": "%s",
                "breed": "Bulldog",
                "height": 45,
                "weight": 18,
                "birthDate": "2021-05-01"
            }
        """.formatted(uniquePetName);


       petId =
                given()
                        .contentType(ContentType.JSON)
                        .body(petJson)
                        .when()
                        .post("/pets")
                        .then()
                        .statusCode(200)
                        .body("name", equalTo(uniquePetName))
                        .body("breed", equalTo("Bulldog"))
                        .extract()
                        .path("id");

//                given()
//                        .contentType(ContentType.JSON)
//                        .body(petJson)
//                        .when()
//                        .post("/pets")
//                        .then()
//                        .statusCode(200)
//                        .body("name", equalTo(uniquePetName))
//                        .extract()
//                        .path("id");
//
//        given()
//                .contentType(ContentType.JSON)
//                .body(petJson)
//                .when()
//                .post("/pets")
//                .then()
//                .statusCode(200)
//                .body("name", equalTo(uniquePetName))
//                .body("breed", equalTo("Bulldog"));
    }



@Test
@Order(2)
public void testGetPetById() {
    given()
            .when()
            .get("/pets/{id}", petId)
            .then()
            .statusCode(200)
            .body("name", equalTo(uniquePetName));
}


@Test
@Order(3)
public void testDeletePet() {

    given()
            .when()
            .delete("/pets/{id}", petId)
            .then()
            .statusCode(anyOf(is(200), is(204)));


}

}

//username for jenkins = admin
//password = 9c7bce44f7e943d1b56d51182d0d4829