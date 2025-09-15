package stepDefinitions;

import utilities.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;

public class HomeSteps {
    HomePage homePage = new HomePage(DriverManager.getDriver());

    @And("The home page should be displayed")
    public void verifyHomePageIsDisplayed(){
        Assert.assertTrue(homePage.sauceDemoTitleIsDisplayed());
    }

    @Then("The product {string} should be displayed")
    public void verifyProductIsDisplayed(String product){
        Assert.assertTrue(homePage.productIsDisplayed(product));
    }

    @And("I add the {string} to the cart")
    public void addProductToCart(String productName){
        homePage.addProductToCart(productName);
    }

    @When("I click on the cart icon")
    public void clickOnCartIcon(){
        homePage.clickOnCartIcon();
    }

    @When("I click on the product {string}")
    public void clickOnProduct(String productName) {
        homePage.clickOnProduct(productName);
    }

    @When("I select the sort option {string}")
    public void selectSortOption(String sortOption) {
        System.out.println("Seleccionando opción de ordenamiento: " + sortOption);
        homePage.selectSortOption(sortOption);
    }

    @Then("The products should be sorted by price from low to high")
    public void verifyProductsSortedLowToHigh() {
        System.out.println("Verificando ordenamiento de precio bajo a alto...");
        Assert.assertTrue("Products are not sorted from low to high",
                homePage.isProductsSortedByPriceLowToHigh());
    }

    @Then("The products should be sorted by price from high to low")
    public void verifyProductsSortedHighToLow() {
        System.out.println("Verificando ordenamiento de precio alto a bajo...");
        Assert.assertTrue("Products are not sorted from high to low",
                homePage.isProductsSortedByPriceHighToLow());
    }

    @Then("The products should be sorted by name from A to Z")
    public void verifyProductsSortedAtoZ() {
        System.out.println("Verificando ordenamiento de nombre A a Z...");
        Assert.assertTrue("Products are not sorted from A to Z",
                homePage.isProductsSortedByNameAtoZ());
    }

    @Then("The products should be sorted by name from Z to A")
    public void verifyProductsSortedZtoA() {
        System.out.println("Verificando ordenamiento de nombre Z a A...");
        Assert.assertTrue("Products are not sorted from Z to A",
                homePage.isProductsSortedByNameZtoA());
    }
}