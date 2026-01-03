package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuComponent extends BasePage {

    private final By menuPanel = By.cssSelector(".bm-menu-wrap");
    private final By logoutLink = By.id("logout_sidebar_link");

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    public void waitUntilOpen() {
        $(menuPanel);
        waits.clickable(logoutLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }
}
