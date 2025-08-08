package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.BasePage;
import utilities.Logs;

import java.util.List;

public class ShoppingCartPage extends BasePage {
    private final By shoppingCartText = By.xpath("//li[text()='Shopping Cart']");
    private final By hereLink = By.xpath("//u[text()='here']");
    private final By cartQuantity = By.cssSelector(".cart_quantity_delete");

    @Override
    public void waitPageToLoad() {
        waitPage(shoppingCartText,this.getClass().getSimpleName());
    }


    @Override
    public void verifyPage() {


    }

    public void  verifyCartEmptyLabel (){
        Logs.info("Verificando el label Cart is Empty ");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(hereLink).isDisplayed())
        );

    }

    public void  clicToHereLink (){
        Logs.info("Haciendo clic en link de Click here to buy products.");
        find(hereLink).click();

    }

    public void  verityCartItems (int productsQ){
        Logs.info("Verificando cuantos productos hay en mi carrito");
        List<WebElement> itemsCartList = findAll(cartQuantity);
        var itemsQ = itemsCartList.size();
        Assertions.assertAll(
                () -> Assertions.assertEquals(itemsQ, productsQ)
        );
    }
}
