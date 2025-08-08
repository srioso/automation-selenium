package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductDetailPage;
import pages.ProductsPage;

public class ProductDetailStepDefinitions {
  ProductDetailPage productDetailPage = new ProductDetailPage();
  ProductsPage productsPage = new ProductsPage();

    @When("El usuario hace clic en el primer producto")
    public void clicToFirstProduct() {
        productsPage.clickToFirstViewProduct();
        productDetailPage.waitPageToLoad();

    }

    @Then("Se verifica el detalle del primer producto")
    public void seVerificaElDetalleDelPrimerProducto() {
        productDetailPage.verifyFirstProduct();
    }

    @When("Se escribe una review con data aleatoria y se da clic al boton submit")
    public void fillReviewProductForm() {
        productDetailPage.fillReviewForm();
    }

    @Then("Se verifica que aparezca del texto {string}")
    public void verifyTextReviewSubmitted(String textReview) {
        productDetailPage.verifyReviewSubmitted(textReview);
    }
}
