// task of hooks is to invoke web browser and website

package hooks;

import configs.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver webDriver ;

    // it will run before each scenario in feature file
    @Before
    public void setUp() {
        webDriver = DriverFactory.initBrowser("chrome");
        webDriver.manage().window().maximize();
        webDriver.get("https://www.automationexercise.com/");
    }
    @After

    public void tearDown(){
        DriverFactory.quitDriver();
    }
}
