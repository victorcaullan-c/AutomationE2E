Feature: Login a SauceDemo

  Background:
    Given el usuario navega a la pagina de SauceDemo

  @LoginOutline
  Scenario Outline: Validar login con múltiples usuarios
    Given el usuario navega a la pagina de SauceDemo
    When ingresa usuario "<usuario>" y "<password>"
    Then se valida mensaje "<mensajeEsperado>"

    Examples:
      | usuario        | password       | mensajeEsperado                                                           |
      | standard_user  | secret_sauce   | Products                                                                  |
      | locked_out_user| secret_sauce   | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user  | wrong_pass     | Epic sadface: Username and password do not match any user in this service |

  @LoginCase1
  Scenario: Usuario ingresa a la pagina Sauce Demo e agrega producto al carro
    Given ingresa las credenciales de usuario "standard_user"
    And selecciona producto "Sauce Labs Backpack"
    When agrego producto a carrito
    And click al carrito si tiene productos
    And click en boton "Checkout"
    When completo formulario de informacion
     |firstName| lastName| postalCode|
     |Juan     | Perez   | 10001     |
    And click en boton "Continue"
    And click en boton finish
    Then valido mensaje "Thank you for your order!"

  @LoginCase2
  Scenario: Usuario ingresa a la pagina Sauce Demo e agrega producto al carro
    Given ingresa las credenciales de usuario "standard_user"
    And selecciona producto "Sauce Labs Bike Light"
    And agrego producto a carrito
    And click al carrito si tiene productos
    And click en boton "Checkout"
    When completo formulario de informacion
      |firstName| lastName| postalCode|
      |Juan     | Perez   | 10001     |
    And click en boton "Continue"
    And click en boton finish
    Then valido mensaje "Thank you for your order!"

  @LoginCase3
  Scenario: Usuario ingresa a la pagina Sauce Demo e agrega mas de un producto al carro
    Given ingresa las credenciales de usuario "standard_user"
    And selecciona producto "Sauce Labs Bike Light"
    And agrego producto a carrito
    And click en boton "Back to products"
    And selecciona producto "Sauce Labs Backpack"
    And agrego producto a carrito
    And click al carrito si tiene productos
    And click en boton "Checkout"
    When completo formulario de informacion
      |firstName| lastName| postalCode|
      |Juan     | Perez   | 10001     |
    And click en "Continue"
    And click en boton "Finish"
    Then valido mensaje "Thank you for your order!"
