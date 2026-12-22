package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object for the products page shown after login. */
public class InventoryPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By addBikeLightButton = By.id("add-to-cart-sauce-labs-bike-light");
    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public void addBackpackToCart() {
        click(addBackpackButton);
    }

    public void addBikeLightToCart() {
        click(addBikeLightButton);
    }

    public void removeBackpackFromCart() {
        click(removeBackpackButton);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

       public boolean isCartBadgeVisible() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(cartBadge));
            return false;
        } catch (org.openqa.selenium.TimeoutException e) {
            return true;
        }
    }
}
