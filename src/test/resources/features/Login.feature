Feature: Login

  Background: Precondition of login
    Given El usuario navega a la página de Signup Login

    @regression
    Scenario: Ingresar con una cuenta creada en Login
      When El usuario completa el formulario de login con "s.oberti96D@gmail.com" y "1234567890" y presiona el boton Login
      Then Se verifica que se rediriga a la pagina Home y que en la parte superior sale Logout y Delete Account
