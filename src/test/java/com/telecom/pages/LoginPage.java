package com.telecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElement campoUsuario;

    @FindBy(id = "password")
    private WebElement campoPassword;

    @FindBy(id = "login-button")
    private WebElement botonLogin;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement mensajeError;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String usuario, String password) {
        // Limpiamos cualquier texto previo o autocompletado antes de escribir
        campoUsuario.clear();
        campoUsuario.sendKeys(usuario);

        campoPassword.clear();
        campoPassword.sendKeys(password);

        botonLogin.click();
    }

    public String validarMensajeError() {
        return mensajeError.getText();
    }
}