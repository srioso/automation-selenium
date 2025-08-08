Feature: Product Details

  Background: Precondition of the feature
    Given El usuario navega a la página de Signup Login
    And El usuario completa el formulario de login con "s.oberti96D@gmail.com" y "1234567890" y presiona el boton Login
    And El usuario hace clic en Products de la parte superior
    And El usuario hace clic en el primer producto

  @regression
    Scenario: Verificar la pagina de los detalles del primer producto
      Then Se verifica el detalle del primer producto

  @regression
    Scenario: Escribir un review de producto con data alaeatoria
      When Se escribe una review con data aleatoria y se da clic al boton submit
      Then Se verifica que aparezca del texto "Thank you for your review."