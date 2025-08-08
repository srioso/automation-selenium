package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class AccountCreatedPage extends BasePage {
    private final By accountCreated = By.xpath("//b[text()='Account Created!']");
    private final By continueBtn = By.xpath("//a[text()='Continue']");

    @Override
    public void waitPageToLoad() {
        waitPage(accountCreated,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de Account Created exitosa");
        Assertions.assertTrue(find(accountCreated).isDisplayed());

    }

    public void clicContinueBtn (){
        Logs.info("Haciendo clic en el btn Continuar");
        find(continueBtn).click();
    }
}
