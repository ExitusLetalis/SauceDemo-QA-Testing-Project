package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void loginAndAddProduct() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();
    }

    @Test
    public void verifyCartContainsProductTest() {

        CartPage cartPage = new CartPage();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1
        );
    }

    @Test
    public void continueShoppingTest() {
        CartPage cartPage = new CartPage();
        cartPage.clickContinueShopping();

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
    }

    @Test
    public void removeProductFromCartTest() {

        CartPage cartPage = new CartPage();

        cartPage.removeFirstProduct();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0
        );
    }
}