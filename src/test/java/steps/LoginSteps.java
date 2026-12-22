package steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(Hooks.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(Hooks.getDriver());

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.open();
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the products page is displayed")
    public void theProductsPageIsDisplayed() {
        assertEquals(inventoryPage.getTitle(), "Products");
    }

    @Then("an error message containing {string} is shown")
    public void anErrorMessageContainingIsShown(String expectedText) {
        assertTrue(loginPage.getErrorMessage().contains(expectedText),
                "Unexpected error message: " + loginPage.getErrorMessage());
    }
}
