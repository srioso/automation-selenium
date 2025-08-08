package utilities;

import org.apache.commons.logging.Log;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
    private final boolean runServer = System.getenv("JOB_NAME") != null;

    public void buildDriver() {
        if (runServer) {
            buildRemoteDriver();
        } else {
            buildLocalDriver();
        }
    }

    public void killDriver() {
        Logs.debug("Matando el driver");
        new WebDriverProvider().get().quit();
    }

    private void buildLocalDriver() {
       var browserProperty = System.getProperty("browser");
       final var headlessMode = System.getProperty("headless")!=null;

       if (browserProperty == null){
           Logs.debug("Asignando valor CHROME por defecto");
           browserProperty = "CHROME";
       }

       final var browser = Browser.valueOf(browserProperty.toUpperCase());

       Logs.debug("Inicializando driver: %s", browser);
       final var driver = switch (browser){
           case CHROME -> {
               final var chromeOptions = new ChromeOptions();
               if (headlessMode){
                   chromeOptions.addArguments("--headless=new");
               }
              yield  new ChromeDriver(chromeOptions);
           }
           case FIREFOX -> {
               final var firefoxOptions = new FirefoxOptions();
               if (headlessMode){
                   firefoxOptions.addArguments("--headless");
               }
               yield  new FirefoxDriver(firefoxOptions);
           }
           case EDGE -> {
               final var edgeOptions = new EdgeOptions();
               if (headlessMode){
                   edgeOptions.addArguments("--headless=new");
               }
               yield new EdgeDriver(edgeOptions);
           }
           case SAFARI -> new SafariDriver();

       };

        Logs.debug("Maximizando pantalla");
        driver.manage().window().maximize();

        Logs.debug("Borrando cookies");
        driver.manage().deleteAllCookies();

        Logs.debug("Asignando driver al webdriver provider");
        new WebDriverProvider().set(driver);
    }

    private void buildRemoteDriver(){

    }

    private enum Browser {
        CHROME,
        FIREFOX,
        EDGE,
        SAFARI
    }
}
