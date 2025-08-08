package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import utilities.BasePage;
import utilities.Logs;

public class HomePage extends BasePage {
    private final By logoutLabel = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLabel = By.cssSelector("a[href='/delete_account']");
    private final By carruselCentral = By.className("carousel-inner");
  //  private final By consentBtn = By.className("fc-button-label"); POP UP
    private final By footer = By.id("footer");
    private final By header = By.id("header");
    private final By footerText = By.xpath("//h2[text()='Subscription']");
    private final By bannerText = By.xpath("//h2[text()='Full-Fledged practice website for Automation Engineers']");
    private final By scrollUpBtn = By.id("scrollUp");
    private final By recommedItemsLabel = By.xpath("//h2[text()='recommended items']");

    Actions actions = new Actions(getDriver());

    @Override
    public void waitPageToLoad() {
        waitPage(carruselCentral,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Logs.info("Verificando la pagina de Home");
        Assertions.assertTrue(find(carruselCentral).isDisplayed());

    }

    public void verifyDeleteLogout (){
        Logs.info("Verificar que se muestren Delete Account y Logout");
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(logoutLabel).isDisplayed()),
                () -> Assertions.assertTrue(find(deleteAccountLabel).isDisplayed())
        );
    }

//    public void clicToConsentBtn (){
//        Logs.info("Haciendo clic en el btn de Consent");
//        find(consentBtn).click();
//    }

    public void scrollDownPage(){
        Logs.info("Haciendo scroll down de la pagina");
        actions.moveToElement(find(footer)).
                perform();

    }

    public void scrollUpPage(){
        Logs.info("Haciendo scroll up de la pagina");
        actions.moveToElement(find(header)).
                perform();
    }

    public void verifyFooterText (String text){
        Logs.info("Verificando texto del Bottom Home Page");
        Assertions.assertAll(
                () -> Assertions.assertEquals(find(footerText).getText(),text),
                () -> Assertions.assertTrue(find(footerText).isDisplayed())
        );
    }

    public void verifyTopBannerText(String txt){
        Logs.info("Verificando texto del Top Home Page");
        var banners = findAll(bannerText);
        for (var banner : banners){
            Assertions.assertAll(
                    () -> Assertions.assertTrue(banner.getText().contains(txt)),
                    () -> Assertions.assertTrue(banner.isDisplayed())
            ); break;
        }

    }
    public void clicToScrollUpBtn (){
        find(scrollUpBtn).click();
    }

    public void verifyRecommendLabel(){
        Assertions.assertTrue(find(recommedItemsLabel).isDisplayed());

    }
}
