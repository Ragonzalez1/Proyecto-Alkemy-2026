# language: es
Característica: Automatización de flujos de e-commerce en SauceDemo

  Antecedentes:
    Dado que el usuario navega a la página de login

  @Smoke
  Escenario: Login exitoso
    Cuando el usuario ingresa las credenciales válidas
    Entonces se redirige a la página del catálogo de productos

  @Regression
  Escenario: Login con credenciales inválidas
    Cuando el usuario ingresa el usuario "usuario_invalido" y la contraseña "clave_cualquiera"
    Entonces se muestra el mensaje de error "Epic sadface: Username and password do not match any user in this service"

  @Regression
  Escenario: Agregar producto al carrito
    Cuando el usuario inicia sesión con "standard_user" y "secret_sauce"
    Y agrega una mochila al carrito
    Y navega al carrito de compras
    Entonces el producto "Sauce Labs Backpack" se visualiza en el carrito

  @Smoke
  Escenario: Flujo completo de compra
    Cuando el usuario inicia sesión con "standard_user" y "secret_sauce"
    Y agrega una mochila al carrito
    Y realiza el checkout con los datos:
      | nombre  | apellido | codigo_postal |
      | Ramiro  | Gonzalez | 4000          |
    Entonces la compra se finaliza con el mensaje "Thank you for your order!"

  @Smoke
  Escenario: Logout
    Cuando el usuario inicia sesión con "standard_user" y "secret_sauce"
    Y cierra la sesión desde el menú lateral
    Entonces el usuario regresa a la pantalla de login

  @DataDriven
  Esquema del escenario: Login con múltiples usuarios
    Cuando el usuario ingresa el usuario "<usuario>" y la contraseña "<password>"
    Entonces se verifica el resultado esperado para el tipo "<tipo>"

    Ejemplos:
      | usuario                 | password     | tipo     |
      | standard_user           | secret_sauce | valido   |
      | locked_out_user         | secret_sauce | bloqueado|