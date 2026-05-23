package com.telecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(className = "inventory_item_name")
    private WebElement itemCarrito;

    @FindBy(id = "checkout")
    private WebElement botonCheckout;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean verificarProductoEnCarrito(String nombreProducto) {
        return itemCarrito.getText().equals(nombreProducto);
    }

    public void irACheckout() {
        botonCheckout.click();
    }
}