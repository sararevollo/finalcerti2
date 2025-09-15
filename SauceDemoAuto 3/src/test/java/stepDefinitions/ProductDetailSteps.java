package stepDefinitions;

import utilities.DriverManager;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.ProductDetailPage;

public class ProductDetailSteps {
    ProductDetailPage productDetailPage = new ProductDetailPage(DriverManager.getDriver());

    @Then("The product detail page should be displayed")
    public void verifyProductDetailPageIsDisplayed() {
        Assert.assertTrue("Product detail page is not displayed",
                productDetailPage.isProductDetailPageDisplayed());
    }

    @Then("The product details should show name, description and price")
    public void verifyProductDetailsAreVisible() {
        Assert.assertFalse("Product name is empty",
                productDetailPage.getProductName().isEmpty());
        Assert.assertFalse("Product description is empty",
                productDetailPage.getProductDescription().isEmpty());
        Assert.assertFalse("Product price is empty",
                productDetailPage.getProductPrice().isEmpty());
    }
}