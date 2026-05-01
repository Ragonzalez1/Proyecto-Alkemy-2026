package com.telecom;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class RecuperatorioTest {
    WebDriver driver;


    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        // CONFIGURACIÓN AVANZADA DE PREFERENCIAS
        Map<String, Object> prefs = new HashMap<>();
        // 1. Desactiva el servicio de credenciales
        prefs.put("credentials_enable_service", false);
        // 2. Desactiva el administrador de contraseñas
        prefs.put("profile.password_manager_enabled", false);
        // 3. ESTA ES LA CLAVE: Desactiva el chequeo de contraseñas filtradas (el cartel de tu foto)
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    void flujoCompletoCompraSauceDemo() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Reportes.screenResults(driver, "Caso1_Login");


        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        Reportes.screenResults(driver, "Caso2_Carrito");

        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("Ramiro");
        driver.findElement(By.id("last-name")).sendKeys("Gonzalez");
        driver.findElement(By.id("postal-code")).sendKeys("4000");
        Reportes.screenResults(driver, "Caso3_InformacionEnvio");

        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("finish")).click();
        String mensajeExito = driver.findElement(By.className("complete-header")).getText();
        Assertions.assertEquals("Thank you for your order!", mensajeExito);
        Reportes.screenResults(driver, "Caso4_TicketFinal");

        driver.findElement(By.id("react-burger-menu-btn")).click();
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        driver.findElement(By.id("logout_sidebar_link")).click();

        boolean enLogin = driver.findElement(By.id("login-button")).isDisplayed();
        Assertions.assertTrue(enLogin);
        Reportes.screenResults(driver, "Caso5_Logout");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}