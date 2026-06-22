package com.telecom.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;

import static io.cucumber.core.options.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports/reporte.html, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm")

// ANOTACIONES REQUISITO ENTREGA FINAL:
@Epic("Epic: Automatización del Core de Negocio E-commerce")
@Feature("Feature: Cobertura de Regresión sobre SauceDemo")
@Story("Story: Implementación y Ejecución Profesional de Escenarios BDD")
public class CucumberTestRunner {
}