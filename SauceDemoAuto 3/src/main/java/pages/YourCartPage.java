package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class YourCartPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id="checkout")
    WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    WebElement continueShoppingButton;

    @FindBy(className = "cart_item")
    List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNamesInCart;

    @FindBy(css = "[data-test*='remove-']")
    List<WebElement> removeButtons;

    public YourCartPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickOnCheckoutButton(){
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
    }

    public void clickOnContinueShoppingButton(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
            continueShoppingButton.click();
        } catch (Exception e) {
            System.out.println("Error al hacer clic en Continue Shopping: " + e.getMessage());
            // Intentar método alternativo usando data-test
            try {
                WebElement button = driver.findElement(By.cssSelector("[data-test='continue-shopping']"));
                button.click();
            } catch (Exception e2) {
                System.out.println("Error en método alternativo: " + e2.getMessage());
            }
        }
    }

    public void removeProductFromCart(String productName) {
        try {
            // Convertir el nombre del producto al formato del data-test attribute
            String removeButtonTestId = "remove-" + productName.replace(" ", "-").toLowerCase();

            System.out.println("Buscando botón remove con data-test: " + removeButtonTestId);

            WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("[data-test='" + removeButtonTestId + "']")));
            removeButton.click();

            System.out.println("Producto removido exitosamente");

            // Esperar a que el elemento sea removido del DOM
            Thread.sleep(2000);

        } catch (Exception e) {
            System.out.println("Error al remover producto con data-test: " + e.getMessage());

            // Intentar método alternativo con ID
            try {
                String removeButtonId = "remove-" + productName.replace(" ", "-").toLowerCase();
                System.out.println("Intentando con ID: " + removeButtonId);

                WebElement removeButton = driver.findElement(By.id(removeButtonId));
                removeButton.click();
                Thread.sleep(2000);

            } catch (Exception e2) {
                System.out.println("Error en método alternativo con ID: " + e2.getMessage());

                // Último intento: buscar por texto del botón
                try {
                    List<WebElement> allRemoveButtons = driver.findElements(
                            By.cssSelector("button[class*='btn_secondary']"));

                    for (WebElement btn : allRemoveButtons) {
                        if (btn.getText().toLowerCase().contains("remove")) {
                            btn.click();
                            Thread.sleep(2000);
                            break;
                        }
                    }
                } catch (Exception e3) {
                    System.out.println("Error en último intento: " + e3.getMessage());
                }
            }
        }
    }

    public boolean isProductInCart(String productName) {
        try {
            // Esperar un momento para que el DOM se actualice
            Thread.sleep(1000);

            // Re-obtener la lista de productos en el carrito
            List<WebElement> currentProductNames = driver.findElements(
                    By.className("inventory_item_name"));

            System.out.println("Productos encontrados en carrito: " + currentProductNames.size());

            for (WebElement element : currentProductNames) {
                String productInCart = element.getText();
                System.out.println("Producto en carrito: " + productInCart);

                if (productInCart.equalsIgnoreCase(productName)) {
                    System.out.println("Producto " + productName + " encontrado en carrito");
                    return true;
                }
            }

            System.out.println("Producto " + productName + " NO encontrado en carrito");
            return false;

        } catch (Exception e) {
            System.out.println("Error al verificar producto en carrito: " + e.getMessage());
            return false;
        }
    }

    public int getCartItemsCount() {
        // Re-obtener los elementos del carrito
        List<WebElement> currentCartItems = driver.findElements(By.className("cart_item"));
        return currentCartItems.size();
    }
}