package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import modelos.Usuario;
import pages.AccountCreatedPage;
import pages.LoginPage;
import pages.SignupPage;
import utilities.CommonFlows;

public class SignupStepDefinitions {
    CommonFlows commonFlows = new CommonFlows();
    SignupPage signupPage = new SignupPage();
    Usuario u = new Usuario();
    AccountCreatedPage accountCreatedPage = new AccountCreatedPage();
    LoginPage loginPage = new LoginPage();

    @Given("El usuario navega a la página de Signup Login")
    public void goToSignupPage() {
        commonFlows.goToSignupPage();
    }

    @When("El usuario completa el formulario de signup con información valida y presiona el boton Sign up")
    public void fillSignupForm() {
        commonFlows.fillNewUserSignup(u.getName(),u.getEmail());
    }

    @And("El usuario completa el formulario de Enter Account Information con datos válidos y presiona el boton Create Account")
    public void fillAccountInformationForm() {
        signupPage.fillAccountInfo(u.getPassword(),u.getDay(),u.getMonth(), u.getYear());
        signupPage.fillAddressInformation(u.getName(),u.getLastname(),u.getAddress(), u.getCountry(),
                u.getState(), u.getCity(), u.getZipcode(), u.getNumber());
    }

    @Then("Se verifica que se llega a la pagina de registro exitoso")
    public void verifySuccesfullyRegister() {
        accountCreatedPage.waitPageToLoad();
        accountCreatedPage.verifyPage();

    }

    @Then("Se verifica que aparezcan los formularios de Login y Signup")
    public void verifyLoginSigupForms() {
        loginPage.waitPageToLoad();
        loginPage.verifyPage();
    }


}
