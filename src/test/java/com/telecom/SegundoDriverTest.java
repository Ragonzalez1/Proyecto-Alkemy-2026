package com.telecom;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class SegundoDriverTest {
    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver.manage().window().maximize();
        driver = new ChromeDriver(options);

    }

    @Test
    void abrirNavegador() throws InterruptedException {
        // 1. Navegar directamente a la página de registro
        driver.get("https://demo.guru99.com/test/newtours/reservation.php");

        // Informacion de contacto
        WebElement passengers = driver.findElement(By.name("passCount"));
        Select select = new Select(passengers);
        select.selectByVisibleText("2");
        Reportes.screenResults(driver, "passengers");

        WebElement departing = driver.findElement(By.name("fromPort"));
        Select selectDep = new Select(departing);
        selectDep.selectByVisibleText("Frankfurt");
        Reportes.screenResults(driver, "departing");


     /*/   driver.findElement(By.name("lastName")).sendKeys("Gonzalez");
        driver.findElement(By.name("phone")).sendKeys("3811234567");
        driver.findElement(By.id("userName")).sendKeys("Ramirogonzalez@email.com");

        driver.findElement(By.name("address1")).sendKeys("Laprida 417");
        driver.findElement(By.name("city")).sendKeys("San Miguel de Tucumán");
        driver.findElement(By.name("state")).sendKeys("Tucumán");
        driver.findElement(By.name("postalCode")).sendKeys("4000");

        // Manejo de Dropdown (Select) para el País
        WebElement countryDropdown = driver.findElement(By.name("country"));
        Select selectCountry = new Select(countryDropdown);
        selectCountry.selectByVisibleText("ARGENTINA");

        // --- User Information ---
        driver.findElement(By.id("email")).sendKeys("juanperez_qa");
        driver.findElement(By.name("password")).sendKeys("Clave123!");
        driver.findElement(By.name("confirmPassword")).sendKeys("Clave123!");

        // Enviar formulario
        driver.findElement(By.name("submit")).click();

        // Validación simple: verificar que llegamos a la página de éxito
        String textoExito = driver.findElement(By.xpath("//font[contains(text(),'Thank you for registering')]")).getText();
        System.out.println("Resultado: " + textoExito);
    }

*/}





    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}