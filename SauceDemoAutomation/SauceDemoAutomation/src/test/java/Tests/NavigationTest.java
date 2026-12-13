package Tests;

import Base.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import Pages.MenuPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class NavigationTest extends BaseTest {

    @BeforeMethod
    public void loginAsStandardUser() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void logoutTest() {

        MenuPage menuPage = new MenuPage();

        menuPage.openMenu();
        menuPage.clickLogout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com")
        );

        Assert.assertTrue(
                driver.findElement(By.id("login-button")).isDisplayed()
        );
    }

    @Test
    public void allItemsNavigationTest() {

        MenuPage menuPage = new MenuPage();

        menuPage.openMenu();
        menuPage.clickAllItems();

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void resetApplicationStateTest() {

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.addFirstProductToCart();

        MenuPage menuPage = new MenuPage();

        menuPage.openMenu();
        menuPage.clickResetAppState();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.className("shopping_cart_badge")
                )
        );

        Assert.assertEquals(
                inventoryPage.getCartBadge(),
                "0"
        );
    }
}