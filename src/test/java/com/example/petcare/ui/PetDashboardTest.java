package com.example.petcare.ui;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetDashboardTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setup() {

        driver = new SafariDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("Browser launched and app loaded at http://localhost:3000");
    }
    @AfterAll
    public static void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
    @Test
    @Order(1)
    public void testAddPet() {
        driver.findElement(By.id("add-name")).sendKeys("Buddy");
        driver.findElement(By.id("add-breed")).sendKeys("Golden Retriever");
        driver.findElement(By.id("add-height")).sendKeys("50");
        driver.findElement(By.id("add-weight")).sendKeys("20");
        driver.findElement(By.id("add-birthDate")).sendKeys("2020-01-01");
        driver.findElement(By.id("add-submit")).click();

        WebElement petRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table//td[text()='Buddy']")));
        assertEquals("Buddy", petRow.getText());
        System.out.println("Pet added successfully");
    }
    @Test
    @Order(2)
    public void testEditPet() {
        driver.findElement(By.xpath("//table//td[text()='Buddy']/following-sibling::td/button[text()='Edit']")).click();

        WebElement nameField = driver.findElement(By.id("upd-name"));
        nameField.clear();
        nameField.sendKeys("BuddyUpdated");
        driver.findElement(By.id("upd-submit")).click();

        WebElement updatedPet = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table//td[text()='BuddyUpdated']")));
        assertEquals("BuddyUpdated", updatedPet.getText());
        System.out.println("Pet updated successfully");
    }
}

//mvn -Dtest=PetDashboardTest test