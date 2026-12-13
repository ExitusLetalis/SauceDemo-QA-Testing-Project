package Tests;

import Base.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import Pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void openProductDetailsTest() {

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.openFirstProduct();

        ProductPage productPage = new ProductPage();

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
    public void returnToProductsTest() {

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.openFirstProduct();

        ProductPage productPage = new ProductPage();

        productPage.backToProducts();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }
}