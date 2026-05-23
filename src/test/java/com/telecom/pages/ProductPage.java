package com.telecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement botonAgregarMochila;

    @FindBy(className = "shopping_cart_link")
    private WebElement iconoCarrito;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void seleccionarProducto() {
        // En SauceDemo se puede interactuar directo o clickear el titulo
    }

    public void agregarAlCarrito() {
        botonAgregarMochila.click();
    }

    public void irAlCarrito() {
        iconoCarrito.click();
    }
}