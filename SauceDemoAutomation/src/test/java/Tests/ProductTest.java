
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void verifyProductDetailsDisplayCorrectInformation() {

        inventoryPage.openFirstProduct();

        Assert.assertFalse(
                productPage.getProductName().isEmpty()
        );

        Assert.assertFalse(
                productPage.getProductDescription().isEmpty()
        );

        Assert.assertTrue(
                productPage.getProductPrice().contains("$")
        );
    }

    @Test
    public void verifyBackToProductsReturnsToInventory() {

        inventoryPage.openFirstProduct();

        productPage.backToProducts();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }
}
