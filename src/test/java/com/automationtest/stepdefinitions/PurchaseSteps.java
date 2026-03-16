package com.automationtest.stepdefinitions;

import com.automationtest.pages.LoginPage;
import com.automationtest.pages.ProductsPage;
import com.automationtest.utils.ConfigReader;
import com.automationtest.hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

public class PurchaseSteps {
    private LoginPage loginPage;
    private ProductsPage productsPage;
    
    public PurchaseSteps() {
        this.loginPage = new LoginPage(Hooks.driver);
        this.productsPage = new ProductsPage(Hooks.driver);
    }
    
    @Given("I am on the SauceDemo login page")
    public void iAmOnTheSauceDemoLoginPage() {
        // O driver já navega para a página no Hooks.setup()
        // Aqui podemos adicionar validações se necessário
        String currentUrl = Hooks.driver.getCurrentUrl();
        assert currentUrl.contains("saucedemo.com") : "Not on SauceDemo login page";
    }
    
    @When("I log in with the username and password")
    public void iLogInWithTheUsernameAndPassword() {
        String username = ConfigReader.getProperty("user");
        String password = ConfigReader.getProperty("password");
        loginPage.login(username, password);
    }
    
    @And("I add the {string} to the cart")
    public void iAddTheProductToTheCart(String productName) {
        productsPage.addProduct(productName);
    }
    
    @Then("the cart icon should show {string} items")
    public void theCartIconShouldShowItems(String itemCount) {
        String actualCount = productsPage.getCartCount();
        assert actualCount.equals(itemCount) : "Expected cart count: " + itemCount + ", but was: " + actualCount;
    }
    
    @When("I proceed to checkout and fill in the details {string}, {string}, and {string}")
    public void iProceedToCheckoutAndFillInTheDetails(String firstName, String lastName, String zipCode) {
        productsPage.goToCart();
        productsPage.proceedToCheckout();
        productsPage.fillCheckoutDetails(firstName, lastName, zipCode);
    }
    
    @And("I complete the purchase")
    public void iCompleteThePurchase() {
        productsPage.completePurchase();
    }
    
    @Then("I should see the success message {string}")
    public void iShouldSeeTheSuccessMessage(String expectedMessage) {
        String actualMessage = productsPage.getSuccessMessage();
        assert actualMessage.equals(expectedMessage) : "Expected message: " + expectedMessage + ", but was: " + actualMessage;
    }

    @When("I log in with invalid credentials {string} and {string}")
    public void iLogInWithInvalidCredentials(String username, String password) {
        loginPage.loginInvalid(username, password);
    }

    @Then("I should see the error message {string}")
    public void iShouldSeeTheErrorMessage(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        assert actualError.contains(expectedError) : "Expected error: " + expectedError + ", but was: " + actualError;
    }

    @And("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        assert loginPage.isOnLoginPage() : "User is not on the login page. Current URL: " + Hooks.driver.getCurrentUrl();
    }

    @When("I remove the {string} from the cart")
    public void iRemoveTheProductFromTheCart(String productName) {
        productsPage.removeProduct(productName);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assert productsPage.isCartEmpty() : "Cart is not empty";
    }
}
