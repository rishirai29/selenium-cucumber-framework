package steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.InventoryPage;
import pages.LoginPage;

public class CartSteps {

    private final LoginPage loginPage = new LoginPage(Hooks.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(Hooks.getDriver());

    @Given("the user is logged in as a standard user")
    public void theUserIsLoggedInAsAStandardUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals(inventoryPage.getTitle(), "Products");
    }

    @When("the user adds the backpack to the cart")
    public void theUserAddsTheBackpackToTheCart() {
        inventoryPage.addBackpackToCart();
    }

    @When("the user adds the bike light to the cart")
    public void theUserAddsTheBikeLightToTheCart() {
        inventoryPage.addBikeLightToCart();
    }

    @When("the user removes the backpack from the cart")
    public void theUserRemovesTheBackpackFromTheCart() {
        inventoryPage.removeBackpackFromCart();
    }

    @Then("the cart shows {string} item(s)")
    public void theCartShowsItems(String count) {
        assertEquals(inventoryPage.getCartCount(), count);
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        assertFalse(inventoryPage.isCartBadgeVisible(), "Cart badge should not be visible");
    }
}
