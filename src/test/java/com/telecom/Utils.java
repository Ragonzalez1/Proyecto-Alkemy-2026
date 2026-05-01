package com.telecom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Utils {

    public void seleccionarPorTexto(WebElement element, String texto) {
        Select select = new Select(element);
        select.selectByVisibleText(texto);
    }

}
