package stepDefinitions;

import utilities.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.YourCartPage;

public class YourCartSteps {
    YourCartPage yourCartPage = new YourCartPage(DriverManager.getDriver());

    @And("I click on the checkout button")
    public void clickOnCheckoutButton(){
        yourCartPage.clickOnCheckoutButton();
    }

    @When("I click on continue shopping button")
    public void clickOnContinueShoppingButton() {
        yourCartPage.clickOnContinueShoppingButton();
    }

    @When("I remove the product {string} from cart")
    public void removeProductFromCart(String productName) {
        yourCartPage.removeProductFromCart(productName);
    }

    @Then("The product {string} should not be in the cart")
    public void verifyProductNotInCart(String productName) {
        Assert.assertFalse("Product " + productName + " is still in cart",
                yourCartPage.isProductInCart(productName));
    }

    @Then("I should be redirected to the home page")
    public void verifyRedirectedToHomePage() {
        // This will be verified by checking if we're back to the inventory page
        Assert.assertTrue("Not redirected to home page",
                DriverManager.getDriver().getCurrentUrl().contains("inventory"));
    }
}