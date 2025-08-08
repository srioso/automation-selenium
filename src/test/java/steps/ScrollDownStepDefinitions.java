package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import utilities.CommonFlows;

public class ScrollDownStepDefinitions {

    HomePage homePage = new HomePage();
    CommonFlows commonFlows = new CommonFlows();


    @Given("El usuario navega a la home page verificando que sea visible")
    public void goToHomePage() {
        commonFlows.goToHomePage();
        
    }

    @When("El usuario hace scroll down hasta el pie de pagina")
    public void doScrollDown() {
        homePage.scrollDownPage();
        
    }

    @Then("Se verifica que el texto {string} este visible")
    public void verifyTextBottom(String text) {
        homePage.verifyFooterText(text);
    }

    @When("El usuario hace clic el el btn de la flecha")
    public void elUsuarioHaceClicElElBtnDeLaFleca() {
        homePage.clicToScrollUpBtn();
    }

    @Then("Se verifica que la pagina se haya subido verificando que el texto {string} sea visible")
    public void verifyTextTop(String text) {
        homePage.verifyTopBannerText(text);
    }


    @When("El usuario hace scroll up hasta el top de pagina")
    public void doScrollUp() {
        homePage.scrollUpPage();
    }
}
