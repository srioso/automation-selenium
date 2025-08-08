Feature: Signup

  Background: Precondition of feature
    Given El usuario navega a la página de Signup Login

  @regression
  Scenario: Verificar ambos formularios de Login y Signup
   Then Se verifica que aparezcan los formularios de Login y Signup

  @regression
  Scenario: Registro exitoso en la página de Signup
    When El usuario completa el formulario de signup con información valida y presiona el boton Sign up
    And El usuario completa el formulario de Enter Account Information con datos válidos y presiona el boton Create Account
    Then Se verifica que se llega a la pagina de registro exitoso
