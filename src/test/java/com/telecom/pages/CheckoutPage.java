package com.telecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends com.telecom.pages.BasePage {

    @FindBy(id = "first-name")
    private WebElement campoNombre;

    @FindBy(id = "last-name")
    private WebElement campoApellido;

    @FindBy(id = "postal-code")
    private WebElement campoCodigoPostal;

    @FindBy(id = "continue")
    private WebElement botonContinuar;

    @FindBy(id = "finish")
    private WebElement botonFinalizar;

    @FindBy(className = "complete-header")
    private WebElement encabezadoExito;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void completarDatos(String nombre, String apellido, String cp) {
        campoNombre.sendKeys(nombre);
        campoApellido.sendKeys(apellido);
        campoCodigoPostal.sendKeys(cp);
        botonContinuar.click();
    }

    public void finalizarCompra() {
        botonFinalizar.click();
    }

    public String obtenerMensajeExito() {
        return encabezadoExito.getText();
    }
}