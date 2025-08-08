package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import utilities.BasePage;
import utilities.Logs;

public class SignupPage extends utilities.BasePage {
    private final By title = By.id("id_gender1");
    private final By passwordInput = By.id("password");
    private final By dayS = By.id("days");
    private final By monthS = By.id("months");
    private final By yearS = By.id("years");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By addressInput = By.id("address1");
    private final By countryS = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileNumberInput = By.id("mobile_number");
    private final By createAccountBtn = By.xpath("//button[text()='Create Account']");

    @Override
    public void waitPageToLoad() {
        waitPage(title,this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(title).isDisplayed()),
                () -> Assertions.assertTrue(find(passwordInput).isDisplayed()),
                () -> Assertions.assertTrue(find(dayS).isDisplayed()),
                () -> Assertions.assertTrue(find(monthS).isDisplayed()),
                () -> Assertions.assertTrue(find(yearS).isDisplayed()),
                () -> Assertions.assertTrue(find(firstNameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(lastNameInput).isDisplayed()),
                () -> Assertions.assertTrue(find(addressInput).isDisplayed()),
                () -> Assertions.assertTrue(find(countryS).isDisplayed()),
                () -> Assertions.assertTrue(find(stateInput).isDisplayed()),
                () -> Assertions.assertTrue(find(cityInput).isDisplayed()),
                () -> Assertions.assertTrue(find(zipcodeInput).isDisplayed()),
                () -> Assertions.assertTrue(find(mobileNumberInput).isDisplayed()),
                () -> Assertions.assertTrue(find(createAccountBtn).isDisplayed())

        );

    }

    public void fillAccountInfo(String password, int day,
                                int month, int year ) {
        Logs.info("Haciendo clic en title");
        find(title).click();
        Logs.info("Escribiendo contrasena");
        find(passwordInput).sendKeys(password);

        var select1= find(dayS);
        var select2= find(monthS);
        var select3= find(yearS);

        Select selectDay = new Select(select1);
        Select selectMonth = new Select(select2);
        Select selectYear = new Select(select3);

        Logs.info("Seleccionando el dia");
        selectDay.selectByValue(String.valueOf(day));
        Logs.info("Seleccionando el mes");
        selectMonth.selectByValue(String.valueOf(month));
        Logs.info("Seleccionando el anio");
        selectYear.selectByValue(String.valueOf(year));

    }

    public void fillAddressInformation (String firstName, String lastName, String address,
                                        String country, String state,String city,String zipcode, String number ){
        Logs.info("Escribiendo el primer nombre");
        find(firstNameInput).sendKeys(firstName);
        Logs.info("Escribiendo el apellido");
        find(lastNameInput).sendKeys(lastName);
        Logs.info("Escribiendo la direccion");
        find(addressInput).sendKeys(address);

        var select= find(countryS);

        Select selectCountry = new Select(select);

        Logs.info("Seleccionando el pais");
        selectCountry.selectByValue(country);

        Logs.info("Escribiendo el estado");
        find(stateInput).sendKeys(state);
        Logs.info("Escribiendo la ciudad");
        find(cityInput).sendKeys(city);
        Logs.info("Escribiendo el zipcode");
        find(zipcodeInput).sendKeys(zipcode);
        Logs.info("Escribiendo el el numero celular");
        find(mobileNumberInput).sendKeys(number);

        Logs.info("Haciendo clic en el btn de create account");
        find(createAccountBtn).click();


    }
}
