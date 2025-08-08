Feature: Products

  Background: Precondition of feature
    Given El usuario navega a la página de Signup Login
    And El usuario completa el formulario de login con "s.oberti96D@gmail.com" y "1234567890" y presiona el boton Login

    @regression
    Scenario: Verify redirection to Products Page
      When El usuario hace clic en el btn de Cart en la parte superior
      Then Se verifica que aparezca el label de Cart is empty
      And El usuario hace clic en el link de here del label
      Then Se verifica el label Cart is empty! que se redirija a la pagina de Products

    @regression
    Scenario: Add 3 products to Cart
      When El usuario hace clic en Products de la parte superior
      And El usaurio agrega 3 items al carrito
      And El usuario hace clic en el btn de Cart en la parte superior
      Then Se verifica que efectivamente existan 3 items en el carrito

    @regression
    Scenario: Verify Products page
      When El usuario hace clic en Products de la parte superior
      Then Se verifica la pagina Products

    @regression
    Scenario: Add to cart from Recommended items
      When El usuario hace scroll down hasta el pie de pagina
      Then Se verifica que RECOMMENDED ITEMS sea visible
      When El usuario hace clic en Add to Cart de un item recomendado
      And El usuario hace clic en el btn de Cart en la parte superior
      Then Se verifica que el item se encuentre en el carrito



    @regression
    Scenario Outline: Verify certain product prices
      When El usuario hace clic en Products de la parte superior
      Then El usuario busca el producto <producto> que debe de tener el precio <precio> y los verifica
      Examples:
      |producto               |precio|
      |"Stylish Dress"        |1500  |
      |"Summer White Top"     |400   |
      |"Fancy Green Top"      |700   |
      |"Madame Top For Women" |1000  |

