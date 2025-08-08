package pages;

import modelos.Usuario;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import utilities.BasePage;
import utilities.Logs;

public class ProductDetailPage extends BasePage {
    private final By titulo = By.xpath("//h2[text()='Blue Top']");
    private final By descripcion = By.xpath("//p[text()='Category: Women > Tops']") ;
    private final By rating = By.cssSelector("img[src='/static/images/product-details/rating.png']");
    private final By costo = By.xpath("//span[contains(text(),'Rs.')]");
    private final By qntyLabel = By.xpath("//label[text()='Quantity:']") ;
    private final By addToCartBtn = By.cssSelector("button.btn.btn-default.cart") ;
    private final By availabilityLabel = By.xpath("//b[text()='Availability:']");
    private final By conditionLabel = By.xpath("//b[text()='Condition:']");
    private final By brandLabel = By.xpath("//b[text()='Brand:']");
    private final By reviewTittle = By.xpath("//a[text()='Write Your Review']");

    private final By nameInput = By.id("name") ;
    private final By emailInput = By.id("email") ;
    private final By reviewInput = By.id("review") ;

    private final By submitBtn = By.id("button-review") ;

    private final By reviewSentText = By.xpath("//div[contains(@class, 'alert-success')]/span");

    @Override
    public void waitPageToLoad() {
        waitPage(reviewTittle,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de detalle de producto");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(costo).isDisplayed()),
                () -> Assertions.assertTrue(find(availabilityLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(conditionLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(brandLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(reviewTittle).isDisplayed())
        );
    }

    public void verifyFirstProduct (){
        Logs.info("Verificando el detalle del primer producto");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(titulo).isDisplayed()),
                () -> Assertions.assertTrue(find(descripcion).isDisplayed()),
                () -> Assertions.assertTrue(find(rating).isDisplayed()),
                () -> Assertions.assertTrue(find(costo).isDisplayed()),
                () -> Assertions.assertTrue(find(qntyLabel).isDisplayed()),

                () -> Assertions.assertTrue(find(addToCartBtn).isDisplayed()),
                () -> Assertions.assertTrue(find(availabilityLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(conditionLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(brandLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(reviewTittle).isDisplayed()),

                () -> Assertions.assertTrue(find(nameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(emailInput).isDisplayed()),
                () -> Assertions.assertTrue(find(reviewInput).isDisplayed()),
                () -> Assertions.assertTrue(find(submitBtn).isDisplayed())
        );

    }

    public void fillReviewForm (){
        Logs.info("Rellenando form de review con data aleatoria");
        Usuario usuario = new Usuario();

        find(nameInput).sendKeys(usuario.getName());
        find(emailInput).sendKeys(usuario.getEmail());
        find(reviewInput).sendKeys(usuario.getMessage());


// Hacer scroll hasta la posición (x=0, y=500)
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollTo(0, 890);");
        find(submitBtn).click();
    }

    public void verifyReviewSubmitted (String textReview){
        Logs.info("Verificando que aparezca texto de review enviada");
        Assertions.assertEquals(find(reviewSentText).getText(),textReview);
    }
}
