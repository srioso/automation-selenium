package utilities;

import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.SignupPage;

public class CommonFlows {
    private WebDriver getDriver(){
        return new WebDriverProvider().get();
    }
    /// //////////////////////////////////////////////////////////////////////////////////

    public void goToHomePage (){
        Logs.info("Navegando a la url");
        getDriver().get("https://www.automationexercise.com/");
        //new HomePage().clicToConsentBtn(); CLIC TO POPUP CONSENT
        new HomePage().waitPageToLoad();
        new HomePage().verifyPage();
    }
    public void goToSignupPage(){
        goToHomePage();
        new pages.TopBar().waitPageToLoad();  // espero que cargue la pagina
        new pages.TopBar().openSignup();

    }

    public void fillNewUserSignup (String name, String email){

        new pages.LoginPage().fillSignup(name,email);
        new SignupPage().waitPageToLoad();
        new SignupPage().verifyPage();
    }

    public void goToLoginCreatedAccountPage (String email, String password){
        goToHomePage();
        new pages.TopBar().waitPageToLoad();  // espero que cargue la pagina
        new pages.TopBar().openSignup();
        new pages.LoginPage().fillLogin(email,password);
        new HomePage().waitPageToLoad();
        new HomePage().verifyPage();

    }

    public void goToProductsPageLogged (String email, String password){

        goToLoginCreatedAccountPage( email,  password);
        new pages.TopBar().openProducts();
    }

    public void goToContactUsPageLogged (String email, String password){
        goToLoginCreatedAccountPage(email,password);
        new pages.TopBar().openContactUs();
        new pages.ContactUsPage().waitPageToLoad();
        new pages.ContactUsPage().verifyPage();

    }




}
