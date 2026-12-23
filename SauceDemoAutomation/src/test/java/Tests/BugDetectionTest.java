
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BugDetectionTest extends BaseTest {

    // Keeps the problem-user login consistent across defect checks.
    private void loginAsProblemUser() {
        loginPage.login("problem_user", "secret_sauce");
        inventoryPage.getPageTitle();
    }

    @Test
    public void verifyAboutNavigationForProblemUser() {

        loginAsProblemUser();

        menuPage.openMenu();
        menuPage.clickAbout();

        Assert.assertTrue(
                menuPage.getCurrentUrl().contains("saucelabs.com"),
                "About navigation did not open the Sauce Labs website."
        );
    }

    @Test
    public void verifyAllProductsCanBeAddedToCartForProblemUser() {

        loginAsProblemUser();

        int expectedProducts = inventoryPage.getProductCount();

        inventoryPage.addAllProductsToCart();

        Assert.assertEquals(
                inventoryPage.getCartBadge(),
                String.valueOf(expectedProducts),
                "Not all products could be added to the cart."
        );
    }

    @Test
    public void verifyProductCanBeRemovedFromProblemUserCart() {

        loginAsProblemUser();

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();

        cartPage.removeFirstProduct();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0,
                "The product was not removed from the cart."
        );
    }

    @Test
    public void verifyProblemUserCanEnterCheckoutLastName() {

        loginAsProblemUser();

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();
        cartPage.clickCheckout();

        checkoutPage.fillCheckoutInformation(
                "Test",
                "User",
                "11000"
        );

        Assert.assertEquals(
                checkoutPage.getLastNameValue(),
                "User",
                "Problem user cannot enter a last name in checkout."
        );
    }
}
