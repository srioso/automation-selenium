package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.ProductsPage;
import pages.ShoppingCartPage;
import pages.TopBar;

public class ProductsStepDefinitions {
    TopBar topBar = new TopBar();
    ShoppingCartPage cart = new ShoppingCartPage();
    ProductsPage productsPage = new ProductsPage();
    HomePage homePage = new HomePage();

    @When("El usuario hace clic en el btn de Cart en la parte superior")
    public void clicToCartTopBar() {
        topBar.waitPageToLoad();
        topBar.openCart();
    }

    @Then("Se verifica que aparezca el label de Cart is empty")
    public void verifyLabelCartIsEmpty() {
        cart.waitPageToLoad();
        cart.verifyCartEmptyLabel();
    }

    @And("El usuario hace clic en el link de here del label")
    public void clicToLinkCartEmptyLabel() {
        cart.clicToHereLink();

    }

    @Then("Se verifica el label Cart is empty! que se redirija a la pagina de Products")
    public void verifyLinkLabelHere() {
        productsPage.waitPageToLoad();
        productsPage.verifyPage();
    }

/// //////////////////////////////////////////////////////////////
    @When("El usuario hace clic en Products de la parte superior")
    public void openProductsPage() {
        topBar.waitPageToLoad();
        topBar.openProducts();
        productsPage.waitPageToLoad();
    }


    @And("El usaurio agrega {int} items al carrito")
    public void addProductsToCart(int items) {
        productsPage.clicToAddToCarts(items);

    }

    @Then("Se verifica que efectivamente existan {int} items en el carrito")
    public void verifyProductsToCart(int items) {
        cart.verifyPage();
        cart.verityCartItems(items);
    }

    @Then("Se verifica la pagina Products")
    public void verifyProductsPage() {
        productsPage.waitPageToLoad();
        productsPage.verifyPage();
    }


    @Then("El usuario busca el producto {string} que debe de tener el precio {int} y los verifica")
    public void findProductPricesAndVerify(String name, int price) {
        productsPage.verifyProductsPrice2(name, price);
    }

    @Then("Se verifica que RECOMMENDED ITEMS sea visible")
    public void verifyRecommendItemsSection() {
        homePage.verifyRecommendLabel();

    }

    @When("El usuario hace clic en Add to Cart de un item recomendado")
    public void clicToRecommendedItems() {
        productsPage.addRecommendedItemToCart(3);

    }

    @Then("Se verifica que el item se encuentre en el carrito")
    public void verifyProductInCartPage() {
        cart.verityCartItems(1);
    }
}
