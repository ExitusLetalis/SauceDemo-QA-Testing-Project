package Tests;

import Base.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyInventoryPageTitleTest() {

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void verifyProductCountTest() {

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(
                inventoryPage.getProductCount(),
                6
        );
    }

    @Test
    public void addProductToCartTest() {

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.addFirstProductToCart();

        Assert.assertEquals(
                inventoryPage.getCartBadge(),
                "1"
        );
    }

    @Test
    public void verifyProductNamesAreDisplayedTest() {

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(
                inventoryPage.getProductNames().size(),
                6
        );
    }
}
