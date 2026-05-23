package com.telecom.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement botonMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement botonLogout;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navegar(String url) {
        driver.get(url);
    }

    public void logout() {
        botonMenu.click();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        botonLogout.click();
    }
}