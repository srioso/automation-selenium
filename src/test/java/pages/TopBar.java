package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.Logs;

public class TopBar extends utilities.BasePage {
    private final By signupLink = By.cssSelector("a[href='/login']");
    private final By cartLink = By.xpath("//a[text()=' Cart']");
    private final By productsLink = By.cssSelector("a[href='/products']");
    private final By contactUsLink = By.cssSelector("a[href='/contact_us']");

    @Override
    public void waitPageToLoad() {
        waitPage(cartLink,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(signupLink).isDisplayed())
        );

    }

    public void openSignup (){
        Logs.info("Haciendo clic a signup/login");
        find(signupLink).click();
    }

    public void openCart (){
        Logs.info("Haciendo clic al carrito");
        find(cartLink).click();
    }

    public void openProducts (){
        Logs.info("Haciendo clic al link de productos");
        find(productsLink).click();
    }

    public void openContactUs (){
        Logs.info("Haciendo clic al link de contact us");
        find(contactUsLink).click();
    }
}
