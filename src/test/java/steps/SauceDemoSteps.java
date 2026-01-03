package steps;

import core.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MenuComponent;
import pages.ProductsPage;

import static org.assertj.core.api.Assertions.assertThat;

public class SauceDemoSteps {

    private final WebDriver driver = DriverFactory.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);
    private final ProductsPage productsPage = new ProductsPage(driver);
    private final MenuComponent menu = new MenuComponent(driver);

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String VALID_PASSWORD = "secret_sauce";

    @Given("I am on the login page of {string}")
    public void i_am_on_the_login_page_of(String url) {
        loginPage.open(url);
        assertThat(loginPage.isAt()).isTrue();
    }

    @When("I enter {string} into the username field")
    public void i_enter_into_the_username_field(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter {string} into the password field")
    public void i_enter_into_the_password_field(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click the {string} button")
    public void i_click_the_button(String buttonName) {
        // Във feature файла използваме единствено Login
        if ("Login".equalsIgnoreCase(buttonName)) {
            loginPage.clickLogin();
        } else {
            throw new IllegalArgumentException("Unsupported button: " + buttonName);
        }
    }

    @Then("I should be redirected to the products page")
    public void i_should_be_redirected_to_the_products_page() {
        assertThat(productsPage.isAt()).isTrue();
    }

    @Then("I should see the page title {string}")
    public void i_should_see_the_page_title(String expectedTitle) {
        assertThat(productsPage.appLogoText()).isEqualTo(expectedTitle);
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String expected) {
        assertThat(loginPage.errorMessage()).isEqualTo(expected);
    }

    @Then("I should remain on the login page")
    public void i_should_remain_on_the_login_page() {
        assertThat(loginPage.isAt()).isTrue();
    }

    @Given("I am successfully logged into the system as {string}")
    public void i_am_successfully_logged_into_the_system_as(String username) {
        loginPage.open(BASE_URL)
                .enterUsername(username)
                .enterPassword(VALID_PASSWORD)
                .clickLogin();
        assertThat(productsPage.isAt()).isTrue();
    }

    @Given("I am successfully logged into the system as {string} and I am on the products page")
    public void i_am_successfully_logged_into_the_system_as_and_i_am_on_the_products_page(String username) {
        i_am_successfully_logged_into_the_system_as(username);
        assertThat(productsPage.isAt()).isTrue();
    }

    @When("I click the menu icon in the top left corner")
    public void i_click_the_menu_icon_in_the_top_left_corner() {
        productsPage.openBurgerMenu();
        menu.waitUntilOpen();
    }

    @When("I click the {string} button from the menu")
    public void i_click_the_button_from_the_menu(String item) {
        if ("Logout".equalsIgnoreCase(item)) {
            menu.clickLogout();
        } else {
            throw new IllegalArgumentException("Unsupported menu item: " + item);
        }
    }

    @Then("I should be redirected back to the login page")
    public void i_should_be_redirected_back_to_the_login_page() {
        assertThat(loginPage.isAt()).isTrue();
    }

    @Then("the username and password fields should be empty")
    public void the_username_and_password_fields_should_be_empty() {
        assertThat(loginPage.isUsernameEmpty()).isTrue();
        assertThat(loginPage.isPasswordEmpty()).isTrue();
    }

    @When("I click the {string} button for the product {string}")
    public void i_click_the_button_for_the_product(String buttonText, String productName) {

        if ("Add to cart".equalsIgnoreCase(buttonText)) {
            productsPage.clickAddToCartFor(productName);
        } else {
            throw new IllegalArgumentException("Unsupported product button: " + buttonText);
        }
    }

    @Then("the shopping cart icon should show that there is {string} item in it")
    public void the_shopping_cart_icon_should_show_that_there_is_item_in_it(String expectedCount) {
        assertThat(productsPage.cartBadgeCountOrEmpty()).isEqualTo(expectedCount);
    }
}
