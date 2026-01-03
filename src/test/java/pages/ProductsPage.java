package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title"); // "Products"
    private final By appLogo = By.cssSelector(".app_logo"); // "Swag Labs"
    private final By burgerMenu = By.id("react-burger-menu-btn");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By addToCartButton = By.cssSelector("#add-to-cart-sauce-labs-backpack");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAt() {
        return currentUrl().contains("/inventory.html") && $(pageTitle).isDisplayed();
    }

    public String appLogoText() {
        return $(appLogo).getText().trim();
    }

    public void openBurgerMenu() {
        click(burgerMenu);
    }

    private By addToCartButtonForProduct(String productName) {

        return By.xpath("//div[normalize-space()='Sauce Labs Backpack']"
                        .formatted(productName));
    }

    public void clickAddToCartFor(String productName) {
        click(addToCartButton);
    }

    public String addToCartButtonTextFor(String productName) {
        return $(addToCartButtonForProduct(productName)).getText().trim();
    }

    public String cartBadgeCountOrEmpty() {
        try {
            return $(cartBadge).getText().trim();
        } catch (Exception ignored) {
            return "";
        }
    }
}

