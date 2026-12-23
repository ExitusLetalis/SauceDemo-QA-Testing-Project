
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyLogoutReturnsUserToLoginPage() {

        menuPage.openMenu();
        menuPage.clickLogout();

        Assert.assertTrue(
                menuPage.getCurrentUrl().contains("saucedemo.com")
        );

        Assert.assertTrue(
                menuPage.isLoginButtonDisplayed()
        );
    }

    @Test
    public void verifyAllItemsNavigationReturnsToInventory() {

        menuPage.openMenu();
        menuPage.clickAllItems();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void verifyResetApplicationStateClearsCartBadge() {

        inventoryPage.addFirstProductToCart();

        menuPage.openMenu();
        menuPage.clickResetAppState();

        Assert.assertEquals(
                inventoryPage.getCartBadge(),
                "0"
        );
    }
}
