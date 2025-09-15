package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage {
    WebDriver driver;

    @FindBy(className = "inventory_details_name")
    WebElement productName;

    @FindBy(className = "inventory_details_desc")
    WebElement productDescription;

    @FindBy(className = "inventory_details_price")
    WebElement productPrice;

    @FindBy(id = "back-to-products")
    WebElement backButton;

    @FindBy(css = "[data-test*='add-to-cart']")
    WebElement addToCartButton;

    public ProductDetailPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isProductDetailPageDisplayed() {
        return productName.isDisplayed() &&
                productDescription.isDisplayed() &&
                productPrice.isDisplayed();
    }

    public String getProductName() {
        return productName.getText();
    }

    public String getProductDescription() {
        return productDescription.getText();
    }

    public String getProductPrice() {
        return productPrice.getText();
    }

    public void clickBackButton() {
        backButton.click();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }
}