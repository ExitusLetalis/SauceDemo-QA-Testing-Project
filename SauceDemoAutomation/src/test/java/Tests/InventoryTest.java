
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyInventoryPageDisplaysProductsTitle() {

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void verifyInventoryDisplaysSixProducts() {

        Assert.assertEquals(
                inventoryPage.getProductCount(),
                6
        );
    }

    @Test
    public void verifyFirstProductCanBeAddedToCart() {

        inventoryPage.addFirstProductToCart();

        Assert.assertEquals(
                inventoryPage.getCartBadge(),
                "1"
        );
    }

    @Test
    public void verifyAllProductNamesAreDisplayed() {

        Assert.assertEquals(
                inventoryPage.getProductNames().size(),
                6
        );
    }
}
