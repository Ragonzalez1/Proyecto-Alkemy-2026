package com.telecom.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.es.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Step;
import io.qameta.allure.Attachment;
import com.telecom.pages.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;
import java.util.HashMap;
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
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        // Evitamos controles de automatización y el cartel de filtración de claves
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--password-store=basic");
        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            // REQUISITO ENTREGA FINAL: Adjuntar Screenshot al reporte Allure si el escenario falla
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Evidencia_Falla_" + scenario.getName());
                adjuntarPantallaAllure();
            }
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot de Evidencia Allure", type = "image/png")
    public byte[] adjuntarPantallaAllure() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Dado("que el usuario navega a la página de login")
    @Step("Navegando a la pantalla de login principal")
    public void queElUsuarioNavegaALaPaginaDeLogin() {
        loginPage.navegar("https://www.saucedemo.com/");
    }

    @Cuando("el usuario ingresa las credenciales válidas")
    @Step("Ingresando credenciales por defecto")
    public void elUsuarioIngresasLasCredencialesValidas() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Entonces("se redirige a la página del catálogo de productos")
    @Step("Validando redirección exitosa al catálogo")
    public void seRedirigeALaPaginaDelCatalogoDeProductos() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Cuando("el usuario ingresa el usuario {string} y la contraseña {string}")
    @Step("Ingresando usuario: {0}")
    public void elUsuarioIngresaElUsuarioYLaContrasena(String usuario, String password) {
        loginPage.login(usuario, password);
    }

    @Entonces("se muestra el mensaje de error {string}")
    @Step("Validando mensaje de error esperado: {0}")
    public void seMuestraElMensajeDeError(String mensajeEsperado) {
        org.openqa.selenium.WebElement errorElement = driver.findElement(org.openqa.selenium.By.xpath("//h3[@data-test='error']"));
        Assertions.assertTrue(errorElement.getText().contains(mensajeEsperado));
    }

    @Cuando("el usuario inicia sesión con {string} y {string}")
    @Step("Login con usuario: {0}")
    public void elUsuarioIniciaSesionConY(String usuario, String password) {
        loginPage.login(usuario, password);
    }

    @Cuando("agrega una mochila al carrito")
    @Step("Agregando producto principal al carrito")
    public void agregaUnaMochilaAlCarrito() {
        productPage.agregarAlCarrito();
    }

    @Cuando("navega al carrito de compras")
    @Step("Navegando hacia la página del carrito")
    public void navegaAlCarritoDeCompras() {
        productPage.irAlCarrito();
    }

    @Entonces("el producto {string} se visualiza en el carrito")
    @Step("Verificando que figure el producto: {0}")
    public void elProductoSeVisualizaEnElCarrito(String nombreProducto) {
        Assertions.assertTrue(cartPage.verificarProductoEnCarrito(nombreProducto));
    }

    @Cuando("realiza el checkout con los datos:")
    @Step("Completando formulario de checkout usando Data Table")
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
    @Step("Validando confirmación de orden: {0}")
    public void laCompraSeFinalizaConElMensaje(String mensajeEsperado) {
        Assertions.assertEquals(mensajeEsperado, checkoutPage.obtenerMensajeExito());
    }

    @Cuando("cierra la sesión desde el menú lateral")
    @Step("Ejecutando proceso de Logout")
    public void cierraLaSesionDesdeElMenuLateral() {
        productPage.logout();
    }

    @Entonces("el usuario regresa a la pantalla de login")
    @Step("Validando retorno a la pantalla de login")
    public void elUsuarioRegresaALaPantallaDeLogin() {
        Assertions.assertTrue(driver.getCurrentUrl().equals("https://www.saucedemo.com/"));
    }

    @Entonces("se verifica el resultado esperado para el tipo {string}")
    @Step("Validando comportamiento de Data-Driven para tipo: {0}")
    public void seRedirigeOBloquea(String tipo) {
        if (tipo.equals("valido")) {
            Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        } else if (tipo.equals("bloqueado")) {
            org.openqa.selenium.WebElement errorElement = driver.findElement(org.openqa.selenium.By.xpath("//h3[@data-test='error']"));
            Assertions.assertTrue(errorElement.getText().contains("Sorry, this user has been locked out."));
        }
    }

    @Step("Simulación de lectura de datos complementarios desde CSV")
    public void leerCSV() {
        String ruta = "src/test/resources/data/usuarios.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                String[] campos = linea.split(",");
                System.out.println("CSV Data -> Usuario: " + campos[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}