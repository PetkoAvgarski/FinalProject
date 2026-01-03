package hooks;

import core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void beforeScenario() {
        DriverFactory.initDriver();
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().deleteAllCookies();
    }

    @After
    public void afterScenario() {
        DriverFactory.quitDriver();
    }
}
