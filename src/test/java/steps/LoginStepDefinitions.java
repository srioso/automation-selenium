package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.LoginPage;

public class LoginStepDefinitions {
    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();


    @When("El usuario completa el formulario de login con {string} y {string} y presiona el boton Login")
    public void fillLoginForm(String user, String password) {
        loginPage.fillLogin(user,password);
        homePage.waitPageToLoad();
    }

    @Then("Se verifica que se rediriga a la pagina Home y que en la parte superior sale Logout y Delete Account")
    public void verifyHomePageLogin() {
        homePage.verifyPage();
        homePage.verifyDeleteLogout();
    }


}
