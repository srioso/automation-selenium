package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class LoginPage extends BasePage {
    private final By emailLogin = By.cssSelector("input[data-qa='login-email']");
    private final By passwordLogin = By.cssSelector("input[data-qa='login-password']");
    private final By btnLogin = By.cssSelector("button[data-qa='login-button']");

    private final By nameSignup = By.cssSelector("input[data-qa='signup-name']");
    private final By emailSignup = By.cssSelector("input[data-qa='signup-email']");
    private final By btnSignup = By.cssSelector("button[data-qa='signup-button']");

    @Override
    public void waitPageToLoad() {
        waitPage(emailLogin,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de Login");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(emailLogin).isDisplayed()),
                () -> Assertions.assertTrue(find(passwordLogin).isDisplayed()),
                () -> Assertions.assertTrue(find(btnLogin).isDisplayed()),
                () -> Assertions.assertTrue(find(nameSignup).isDisplayed()),
                () -> Assertions.assertTrue(find(emailSignup).isDisplayed()),
                () -> Assertions.assertTrue(find(btnSignup).isDisplayed())
        );
    }

    public void fillLogin(String email, String password) {
        Logs.info("Escribiendo el email");
        find(emailLogin).sendKeys(email);
        Logs.info("Escribiendo la password");
        find(passwordLogin).sendKeys(password);
        Logs.info("Haciendo clic en el btn de Login");
        find(btnLogin).click();


    }
    public void fillSignup(String name, String email) {
        Logs.info("Escribiendo el nombre");
        find(nameSignup).sendKeys(name);
        Logs.info("Escribiendo el email");
        find(emailSignup).sendKeys(email);
        Logs.info("Haciendo clic en el btb de Signup");
        find(btnSignup).click();


    }
}
