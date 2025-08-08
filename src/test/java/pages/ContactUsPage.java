package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import utilities.Logs;

public class ContactUsPage extends utilities.BasePage {
    private final By contactusTittle = By.xpath(("//h2[text()='Contact ']"));

    private final By nameInput = By.cssSelector("input[name='name']");
    private final By emailInput = By.cssSelector("input[name='email']");
    private final By subjectInput =  By.cssSelector("input[name='subject']");
    private final By messageInpput = By.id("message");

    private final By uploadFileBtn = By.cssSelector(("input[name='upload_file']"));
    private final By submitBtn = By.cssSelector("input[name='submit']");

    private final By successfullyText = By.cssSelector(".status.alert.alert-success");


    @Override
    public void waitPageToLoad() {
        waitPage(contactusTittle,this.getClass().getSimpleName());
    }


    @Override
    public void verifyPage() {
        Logs.info("Verificando el contenido de la pagina contact us");

        Assertions.assertAll(
                () ->  Assertions.assertTrue(find(contactusTittle).isDisplayed()),
                () ->  Assertions.assertTrue(find(nameInput).isDisplayed()),
                () ->  Assertions.assertTrue(find(emailInput).isDisplayed()),
                () ->  Assertions.assertTrue(find(subjectInput).isDisplayed()),
                () ->  Assertions.assertTrue(find(messageInpput).isDisplayed()),
                () ->  Assertions.assertTrue(find(uploadFileBtn).isDisplayed()),
                () ->  Assertions.assertTrue(find(submitBtn).isDisplayed())
        );
    }


    public void fillContactUs(String name, String email, String subject, String message){
        Logs.info("Rellenando formulario de Contact Us");
        find(nameInput).sendKeys(name);
        find(emailInput).sendKeys(email);
        find(subjectInput).sendKeys(subject);
        find(messageInpput).sendKeys(message);
        find(submitBtn).sendKeys("src/test/resources/img/Capture001.JPG"); //acuerdate de agregar esta img


    }

    public void clicToSubmitBtn (){
        Logs.info("Haciendo clic en el btn de Sumbmit");
        find(submitBtn).click();
        Alert alert = getDriver().switchTo().alert();
        alert.accept();
    }

    public void verifyTextSubmitted (String successText){
        Logs.info("Verificando text de submitted successfully");
        Assertions.assertEquals(find(successfullyText).getText(),successText);

    }
}
