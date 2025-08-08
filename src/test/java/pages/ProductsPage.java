package pages;

import modelos.PrecioProducto;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Logs;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends utilities.BasePage {

    private final By continueShoppingBtn = By.xpath("//button[text()='Continue Shopping']");
    private final By viewProducts = By.xpath("//a[text()='View Product']");

    private final By addToCartBtns = By.cssSelector(".productinfo.text-center a[data-product-id]");
    private final By allProductsText = By.xpath("//h2[text()='All Products']");
    private final By specialOfferImg = By.id("sale_image");
    private final By searchInput = By.id("search_product");
    private final By categoryText = By.xpath("//h2[text()='Category']");
    private final By brandsText = By.xpath("//h2[text()='Brands']");

    private final By precio = By.xpath("//div[@class='productinfo text-center']/h2");
    private final By cartBtnRecommendItems = By.cssSelector("#recommended-item-carousel .btn.btn-default.add-to-cart");


    private By getItemPrice(String itemName){ //encontrar localizador de label precio
        return RelativeLocator
                .with(By.xpath("//div[@class='productinfo text-center']/h2"))
                .above(getItemName(itemName));
    }


    private By getItemName(String itemName) { //localizador dinámico
        final var xpath = String.format("//p[text()='%s' and not(ancestor::div[contains(@class, 'product-overlay')])]", itemName);
        return By.xpath(xpath);
    }


    @Override
    public void waitPageToLoad() {
        waitPage(allProductsText,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando el contenido de la pagina de Productos");

        Assertions.assertAll(
                () -> Assertions.assertTrue(find(allProductsText).isDisplayed()),
                () -> Assertions.assertTrue(findAll(addToCartBtns).get(1).isDisplayed()),
                () -> Assertions.assertTrue(find(specialOfferImg).isDisplayed()),
                () -> Assertions.assertTrue(find(searchInput).isDisplayed()),
                () -> Assertions.assertTrue(find(categoryText).isDisplayed()),
                () -> Assertions.assertTrue(find(brandsText).isDisplayed())

        );
    }

    public void clicToAddToCarts (int btnCart){
        Logs.info("Haciendo clic en los n  botones de carrito");

        List<WebElement> buyBtns = findAll(addToCartBtns);


        for (var i = 0; i < btnCart ; i++) {
            Logs.debug("Hacer scroll hacia el btn de carrito");
            JavascriptExecutor js = (JavascriptExecutor) getDriver();
            js.executeScript("arguments[0].scrollIntoView(true);", buyBtns.get(i));

            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            Logs.info("Haciendo clic en el btn de los carts");
            buyBtns.get(i).click();
            Logs.debug("Esperando a que sea visible el btn de continue shopping");
            WebElement continueButton = wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingBtn));
            Logs.info("Haciendo clic en el btn de continue shopping");
            continueButton.click();
        }
    }

    public void addRecommendedItemToCart (int numItem){
        Logs.info("Haciendo clic a los n botonos de carrito de items recomendados");

        var buyBtns = findAll(cartBtnRecommendItems);
        buyBtns.get(numItem).click();


    }

    public void clickToFirstViewProduct(){
        Logs.debug("Hacer scroll hacia el btn de view product");
        var viewProductsBtns = findAll(viewProducts);

        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView(true);", viewProductsBtns.get(0));

        viewProductsBtns.get(0).click();
    }

    // VERIFICANDO PRECIO CON DATA DE UN EXCEL DE PRODUCTOS CON SUS PRECIOS
    public void  verifyProductsPrice (List<PrecioProducto> listaProductos){
        Logs.info("Verificando el precio de los productos");

        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView(true);", find(precio));

         Assertions.assertAll(
                listaProductos.stream().map(item -> () -> {
                    final var priceLabel = find(getItemPrice(item.getName()));
                    final var price = Double.parseDouble(priceLabel.getText().
                            replace("$", "")
                    );
                    Assertions.assertEquals(price, item.getPrice(),
                            String.format("Fallo: %s", item.getName())
                    );
                })
        );

    }


    //Tarea con EXCEL PRECIO DE PRODUCTOS DATOS CON PARAMETROS
    public void  verifyProductsPrice2 (String name, int prices){
        Logs.info("Verificando el precio de los productos");

        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView(true);", find(precio));


            final var priceLabel = find(getItemPrice(name));
            final var price = Integer.parseInt(priceLabel.getText().
                    replace("Rs. ",""));
            Assertions.assertEquals(price,prices,String.format("Fallo: %s",name));

    }



}
