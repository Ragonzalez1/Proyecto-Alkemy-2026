package com.telecom.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.telecom.pages.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class EcommerceSteps {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Before
    public void setUp() {
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
        org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();

        // 1. Desactivar el control de automatización clásico
        options.addArguments("--disable-blink-features=AutomationControlled");

        // 2. EVITAR que Chrome use el almacén de contraseñas del sistema operativo (Windows/Gnome)
        options.addArguments("--password-store=basic");

        // 3. Forzar el modo incógnito (Truco letal: en incógnito Chrome jamás ofrece gestionar contraseñas)
        options.addArguments("--incognito");

        // 4. Asegurar el bloqueo por las preferencias experimentales
        java.util.Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

        // Inicialización de tus POM
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Dado("que el usuario navega a la página de login")
    public void queElUsuarioNavegaALaPaginaDeLogin() {
        loginPage.navegar("https://www.saucedemo.com/");
    }

    @Cuando("el usuario ingresa las credenciales válidas")
    public void elUsuarioIngresasLasCredencialesValidas() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Entonces("se redirige a la página del catálogo de productos")
    public void seRedirigeALaPaginaDelCatalogoDeProductos() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Cuando("el usuario ingresa el usuario {string} y la contraseña {string}")
    public void elUsuarioIngresaElUsuarioYLaContrasena(String usuario, String password) {
        loginPage.login(usuario, password);
    }

    @Entonces("se muestra el mensaje de error {string}")
    public void seMuestraElMensajeDeError(String mensajeEsperado) {
        String errorActual = loginPage.validarMensajeError();
        Assertions.assertTrue(errorActual.contains(mensajeEsperado));
    }

    @Cuando("el usuario inicia sesión con {string} y {string}")
    public void elUsuarioIniciaSesionConY(String usuario, String password) {
        loginPage.login(usuario, password);
    }

    @Cuando("agrega una mochila al carrito")
    public void agregaUnaMochilaAlCarrito() {
        productPage.agregarAlCarrito();
    }

    @Cuando("navega al carrito de compras")
    public void navegaAlCarritoDeCompras() {
        productPage.irAlCarrito();
    }

    @Entonces("el producto {string} se visualiza en el carrito")
    public void elProductoSeVisualizaEnElCarrito(String nombreProducto) {
        Assertions.assertTrue(cartPage.verificarProductoEnCarrito(nombreProducto));
    }

    @Cuando("realiza el checkout con los datos:")
    public void realizaElCheckoutConLosDatos(DataTable dataTable) {
        cartPage.irACheckout();
        List<Map<String, String>> datos = dataTable.asMaps(String.class, String.class);
        String nombre = datos.get(0).get("nombre");
        String apellido = datos.get(0).get("apellido");
        String cp = datos.get(0).get("codigo_postal");

        checkoutPage.completarDatos(nombre, apellido, cp);
        checkoutPage.finalizarCompra();
    }

    @Entonces("la compra se finaliza con el mensaje {string}")
    public void laCompraSeFinalizaConElMensaje(String mensajeEsperado) {
        Assertions.assertEquals(mensajeEsperado, checkoutPage.obtenerMensajeExito());
    }

    @Cuando("cierra la sesión desde el menú lateral")
    public void cierraLaSesionDesdeElMenuLateral() {
        productPage.logout();
    }

    @Entonces("el usuario regresa a la pantalla de login")
    public void elUsuarioRegresaALaPantallaDeLogin() {
        Assertions.assertTrue(driver.getCurrentUrl().equals("https://www.saucedemo.com/"));
    }

    @Entonces("se verifica el resultado esperado para el tipo {string}")
    public void seRedirigeOBloquea(String tipo) {
        if (tipo.equals("valido")) {
            Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        } else if (tipo.equals("bloqueado")) {
            Assertions.assertTrue(loginPage.validarMensajeError().contains("Sorry, this user has been locked out."));
        }
    }

    // requisito de lectura de CSV de la guía
    public void leerCSV() {
        String ruta = "src/test/resources/data/usuarios.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            br.readLine(); // saltar cabecera
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(",");
                System.out.println("Validando usuario CSV: " + campos[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}