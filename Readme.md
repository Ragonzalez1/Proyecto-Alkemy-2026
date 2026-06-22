# 🚀 Proyecto Final Automatización - SauceDemo (Alkemy 2026)

## 📌 Descripción del Proyecto
Este proyecto contiene la suite de pruebas automatizadas de extremo a extremo (E2E) para el e-commerce **SauceDemo**, desarrollada como entregable unificado para la **Entrega 3 (BDD/Cucumber)** y la **Entrega Final (Allure Reports)**.

El diseño se basa en una arquitectura robusta y escalable utilizando **Java** y el patrón de diseño **Page Object Model (POM)**.

---

## 🛠️ Tecnologías y Frameworks Utilizados
* **Lenguaje:** Java 17
* **Automatización:** Selenium WebDriver (Chrome)
* **Framework de Pruebas:** JUnit 5 (Suite Engine)
* **Enfoque BDD:** Cucumber 7 (Gherkin en Español)
* **Estrategia de Datos:** Data Tables y Data-Driven Testing (Lectura de archivo externo `.csv`)
* **Reportes Profesionales:** Allure Reports & Cucumber HTML Reports

---

## 📈 Cobertura de Escenarios (Gherkin)
Se implementaron y ejecutaron con éxito los siguientes escenarios obligatorios:
1. **Login exitoso:** Validación de ingreso con usuario estándar.
2. **Login con credenciales inválidas:** Control de manejo de errores en el formulario.
3. **Agregar producto al carrito:** Flujo de interacción con el catálogo.
4. **Flujo completo de compra:** Flujo E2E usando **Data Tables** para los datos de facturación.
5. **Logout:** Cierre de sesión y retorno seguro a la pantalla de login.
6. **Scenario Outline (Esquema del escenario):** Pruebas parametrizadas de múltiples usuarios consumiendo datos dinámicos.

---

## 📊 Reportes y Evidencias (Entrega Final)
El framework cuenta con las siguientes características avanzadas de reporte:
* **Anotaciones Semánticas:** Uso estricto de `@Epic`, `@Feature`, `@Story` en el Runner y `@Step` en las definiciones de pasos para un desglose detallado del negocio.
* **Capturas de Pantalla Automáticas (Screenshots):** Implementación de Hooks `@After` con la interfaz `TakesScreenshot` para adjuntar de manera nativa evidencias en formato de imagen dentro del reporte de Allure ante cualquier fallo o finalización.

---

## 🚀 Instrucciones de Ejecución

### 1. Ejecución de las Pruebas (Consola)
Para compilar el proyecto de forma limpia y correr toda la suite de Cucumber, ejecutar:
```powershell
mvn clean test