
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void loginAndAddProductToCart() {

        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();
    }

    @Test
    public void verifyCartContainsOneAddedProduct() {

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1
        );
    }

    @Test
    public void verifyContinueShoppingReturnsToInventory() {

        cartPage.clickContinueShopping();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void verifyProductCanBeRemovedFromCart() {

        cartPage.removeFirstProduct();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0
        );
    }
}
