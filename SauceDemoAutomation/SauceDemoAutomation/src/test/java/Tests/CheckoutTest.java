package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void prepareCheckout() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();

        CartPage cartPage = new CartPage();

        cartPage.clickCheckout();
    }

    @Test
    public void validCheckoutTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.fillCheckoutInformation(
                "Jane",
                "Smith",
                "11000"
        );

        checkoutPage.clickContinue();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two")
        );

        checkoutPage.clickFinish();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("complete-header")
                )
        );

        Assert.assertEquals(
                checkoutPage.getConfirmationMessage(),
                "Thank you for your order!"
        );
    }

    @Test
    public void emptyFirstNameTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.fillCheckoutInformation(
                "",
                "Smith",
                "11000"
        );

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains(
                        "First Name is required"
                )
        );
    }

    @Test
    public void emptyLastNameTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.fillCheckoutInformation(
                "Jane",
                "",
                "11000"
        );

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains(
                        "Last Name is required"
                )
        );
    }

    @Test
    public void emptyPostalCodeTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.fillCheckoutInformation(
                "Jane",
                "Smith",
                ""
        );

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains(
                        "Postal Code is required"
                )
        );
    }

    @Test
    public void cancelCheckoutTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.clickCancel();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart")
        );
    }

    @Test
    public void verifyCheckoutTotalTest() {

        CheckoutPage checkoutPage = new CheckoutPage();

        checkoutPage.fillCheckoutInformation(
                "Jane",
                "Smith",
                "11000"
        );

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getTotalPrice(),
                "Total: $32.39"
        );
    }
}