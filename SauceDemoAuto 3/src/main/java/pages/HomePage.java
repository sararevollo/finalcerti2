package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(className = "app_logo")
    WebElement sauceDemoTitle;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(css = "[data-test='shopping-cart-link']")
    WebElement cartIcon;

    @FindBy(css = "[data-test='product-sort-container']")
    WebElement sortDropdown;

    @FindBy(className = "inventory_item_price")
    List<WebElement> productPrices;

    @FindBy(className = "inventory_item")
    List<WebElement> inventoryItems;

    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean sauceDemoTitleIsDisplayed() {
        return sauceDemoTitle.isDisplayed();
    }

    public boolean productIsDisplayed(String expectedProductName){
        for (WebElement element: productNames){
            String actualProductName = element.getText();
            if(actualProductName.equalsIgnoreCase(expectedProductName)){
                return true;
            }
        }
        return false;
    }

    public void addProductToCart(String productName){
        String productId = "add-to-cart-" + productName.replace(" ", "-").toLowerCase();
        WebElement addToCartButton = driver.findElement(By.id(productId));
        addToCartButton.click();
    }

    public void clickOnCartIcon(){
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        cartIcon.click();
    }

    public void clickOnProduct(String productName) {
        for (WebElement element : productNames) {
            if (element.getText().equalsIgnoreCase(productName)) {
                element.click();
                break;
            }
        }
    }

    public void selectSortOption(String sortOption) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));

            Select select = new Select(sortDropdown);

            // Mapear las opciones del texto visible al valor del option
            String optionValue = "";
            switch (sortOption.toLowerCase()) {
                case "name (a to z)":
                    optionValue = "az";
                    break;
                case "name (z to a)":
                    optionValue = "za";
                    break;
                case "price (low to high)":
                    optionValue = "lohi";
                    break;
                case "price (high to low)":
                    optionValue = "hilo";
                    break;
            }

            if (!optionValue.isEmpty()) {
                select.selectByValue(optionValue);
                // Esperar a que la página se actualice después del ordenamiento
                Thread.sleep(2000);
            }

        } catch (Exception e) {
            System.out.println("Error al seleccionar opción de ordenamiento: " + e.getMessage());
        }
    }

    public boolean isProductsSortedByPriceLowToHigh() {
        try {
            // Esperar un momento para que los elementos se actualicen
            Thread.sleep(1000);

            // Re-obtener los elementos de precio después del ordenamiento
            List<WebElement> currentPrices = driver.findElements(By.className("inventory_item_price"));

            if (currentPrices.size() < 2) {
                return true; // Si hay menos de 2 productos, se considera ordenado
            }

            for (int i = 0; i < currentPrices.size() - 1; i++) {
                double currentPrice = Double.parseDouble(currentPrices.get(i).getText().replace("$", ""));
                double nextPrice = Double.parseDouble(currentPrices.get(i + 1).getText().replace("$", ""));

                System.out.println("Precio " + i + ": $" + currentPrice);
                System.out.println("Precio " + (i+1) + ": $" + nextPrice);

                if (currentPrice > nextPrice) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error al verificar ordenamiento: " + e.getMessage());
            return false;
        }
    }

    public boolean isProductsSortedByPriceHighToLow() {
        try {
            // Esperar un momento para que los elementos se actualicen
            Thread.sleep(1000);

            // Re-obtener los elementos de precio después del ordenamiento
            List<WebElement> currentPrices = driver.findElements(By.className("inventory_item_price"));

            if (currentPrices.size() < 2) {
                return true; // Si hay menos de 2 productos, se considera ordenado
            }

            for (int i = 0; i < currentPrices.size() - 1; i++) {
                double currentPrice = Double.parseDouble(currentPrices.get(i).getText().replace("$", ""));
                double nextPrice = Double.parseDouble(currentPrices.get(i + 1).getText().replace("$", ""));

                System.out.println("Precio " + i + ": $" + currentPrice);
                System.out.println("Precio " + (i+1) + ": $" + nextPrice);

                if (currentPrice < nextPrice) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error al verificar ordenamiento: " + e.getMessage());
            return false;
        }
    }

    public boolean isProductsSortedByNameAtoZ() {
        try {
            Thread.sleep(1000);

            List<WebElement> currentNames = driver.findElements(By.className("inventory_item_name"));

            if (currentNames.size() < 2) {
                return true;
            }

            for (int i = 0; i < currentNames.size() - 1; i++) {
                String currentName = currentNames.get(i).getText().toLowerCase();
                String nextName = currentNames.get(i + 1).getText().toLowerCase();

                System.out.println("Nombre " + i + ": " + currentName);
                System.out.println("Nombre " + (i+1) + ": " + nextName);

                if (currentName.compareTo(nextName) > 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error al verificar ordenamiento por nombre A-Z: " + e.getMessage());
            return false;
        }
    }

    public boolean isProductsSortedByNameZtoA() {
        try {
            Thread.sleep(1000);

            List<WebElement> currentNames = driver.findElements(By.className("inventory_item_name"));

            if (currentNames.size() < 2) {
                return true;
            }

            for (int i = 0; i < currentNames.size() - 1; i++) {
                String currentName = currentNames.get(i).getText().toLowerCase();
                String nextName = currentNames.get(i + 1).getText().toLowerCase();

                System.out.println("Nombre " + i + ": " + currentName);
                System.out.println("Nombre " + (i+1) + ": " + nextName);

                if (currentName.compareTo(nextName) < 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error al verificar ordenamiento por nombre Z-A: " + e.getMessage());
            return false;
        }
    }
}