package com.telecom.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.telecom.pages.*;
import com.telecom.Reportes;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CompraPomTest {
    private static WebDriver driver;
    private static LoginPage loginPage;
    private static ProductPage productPage;
    private static CartPage cartPage;
    private static CheckoutPage checkoutPage;

    @BeforeAll
    static void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        // Evitar deteccion de automatizacion basica
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        // Desactivar bloqueo por contraseñas filtradas (Leak Detection)
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Inicializacion de las Page Objects
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    @Order(1)
    void validarLoginFallido() {
        loginPage.navegar("https://www.saucedemo.com/");
        loginPage.login("user_invalido", "clave_cualquiera");

        String textoError = loginPage.validarMensajeError();
        Assertions.assertTrue(textoError.contains("Username and password do not match any user in this service"));
        Reportes.screenResults(driver, "POM_1_LoginFallido");
    }

    @Test
    @Order(2)
    void validarLoginExitoso() {
        loginPage.navegar("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");

        Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        Reportes.screenResults(driver, "POM_2_LoginExitoso");
    }

    @Test
    @Order(3)
    void validarAgregarAlCarrito() {
        productPage.agregarAlCarrito();
        productPage.irAlCarrito();
        Reportes.screenResults(driver, "POM_3_Carrito");
    }

    @Test
    @Order(4)
    void validarProductoEnCarrito() {
        boolean estaElProducto = cartPage.verificarProductoEnCarrito("Sauce Labs Backpack");
        Assertions.assertTrue(estaElProducto);

        cartPage.irACheckout();
        Reportes.screenResults(driver, "POM_4_ValidarProducto");
    }

    @Test
    @Order(5)
    void validarFlujoCompletoCompra() {
        checkoutPage.completarDatos("Ramiro", "Gonzalez", "4000");
        checkoutPage.finalizarCompra();

        String mensajeFinal = checkoutPage.obtenerMensajeExito();
        Assertions.assertEquals("Thank you for your order!", mensajeFinal);
        Reportes.screenResults(driver, "POM_5_CompraFinalizada");
    }

    @Test
    @Order(6)
    void validarLogout() {
        checkoutPage.logout();
        Assertions.assertTrue(driver.getCurrentUrl().equals("https://www.saucedemo.com/") || driver.getCurrentUrl().contains("index"));
        Reportes.screenResults(driver, "POM_6_Logout");
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}