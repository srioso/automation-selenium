package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import modelos.Usuario;
import pages.ContactUsPage;
import pages.TopBar;

public class ContactUsStepDefinitions {
    TopBar topBar = new TopBar();
    ContactUsPage contactUsPage = new ContactUsPage();
    Usuario usuario = new Usuario();


    @When("El usuario hace clic Contact us de la barra superior")
    public void openContactUsPage() {
        topBar.openContactUs();
    }

    @Then("Se verifica la pagina de Contact us")
    public void verifyContactUsPage() {
        contactUsPage.waitPageToLoad();
        contactUsPage.verifyPage();
    }

    @When("El usuario rellena el formulario con data aleatoria")
    public void fillContactUsForm() {
        contactUsPage.fillContactUs(usuario.getName(), usuario.getEmail(),
                usuario.getSubject(), usuario.getMessage());
    }

    @And("El usuario hace clic al boton de Submit")
    public void elUsuarioHaceClicAlBotonDeSubmit() {
        contactUsPage.clicToSubmitBtn();
    }

    @Then("Se verifica el texto {string}")
    public void verifySuccessText(String successText) {
        contactUsPage.verifyTextSubmitted(successText);
    }
}
