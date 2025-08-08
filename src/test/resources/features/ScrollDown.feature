Feature: Scroll Down

  Background: Precondition of the feature
    Given El usuario navega a la home page verificando que sea visible
    When El usuario hace scroll down hasta el pie de pagina
    Then Se verifica que el texto "SUBSCRIPTION" este visible

    Scenario: Verify Scroll Up using 'Arrow' button and Scroll Down functionality
      When El usuario hace clic el el btn de la flecha
      Then Se verifica que la pagina se haya subido verificando que el texto "Full-Fledged practice website for Automation Engineers" sea visible


    Scenario: Verify Scroll Up without 'Arrow' button and Scroll Down functionality
      When El usuario hace scroll up hasta el top de pagina
      Then Se verifica que la pagina se haya subido verificando que el texto "Full-Fledged practice website for Automation Engineers" sea visible
