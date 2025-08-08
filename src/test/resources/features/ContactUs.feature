Feature: Contact us

  Background: Precondition of feature
    Given El usuario navega a la página de Signup Login
    And El usuario completa el formulario de login con "s.oberti96D@gmail.com" y "1234567890" y presiona el boton Login
    When El usuario hace clic Contact us de la barra superior

  @regression
  Scenario: Verificar la pagina de Contact Us
    Then Se verifica la pagina de Contact us

  @regression
  Scenario: Rellenar formulario de contact us con data aleatoria
    When El usuario rellena el formulario con data aleatoria
    And El usuario hace clic al boton de Submit
    Then Se verifica el texto "Success! Your details have been submitted successfully."
