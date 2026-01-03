package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String url) {
        driver.get(url);
        // чакаме username полето да се визуализира като индикатор, че сме на login страница
        $(username);
        return this;
    }

    public LoginPage enterUsername(String value) {
        type(username, value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        type(password, value);
        return this;
    }

    public void clickLogin() {
        click(loginBtn);
    }

    public String errorMessage() {
        return $(error).getText().trim();
    }

    public boolean isAt() {
        return currentUrl().contains("saucedemo.com") && $(loginBtn).isDisplayed();
    }

    public boolean isUsernameEmpty() {
        return $(username).getAttribute("value").isEmpty();
    }

    public boolean isPasswordEmpty() {
        return $(password).getAttribute("value").isEmpty();
    }
}
