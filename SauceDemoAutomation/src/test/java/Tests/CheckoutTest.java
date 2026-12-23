
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void prepareCheckout() {

        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addFirstProductToCart();
        inventoryPage.openShoppingCart();

        cartPage.clickCheckout();
    }

    @Test
    public void verifyValidCheckoutCompletesSuccessfully() {

        checkoutPage.fillCheckoutInformation(
                "Jane",
                "Smith",
                "11000"
        );

        checkoutPage.clickContinue();

        Assert.assertTrue(
                checkoutPage.getCurrentUrl().contains("checkout-step-two")
        );

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getConfirmationMessage(),
                "Thank you for your order!"
        );
    }

    @Test
    public void verifyCheckoutRequiresFirstName() {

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
    public void verifyCheckoutRequiresLastName() {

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
    public void verifyCheckoutRequiresPostalCode() {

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
    public void verifyCancelCheckoutReturnsToCart() {

        checkoutPage.clickCancel();

        Assert.assertTrue(
                checkoutPage.getCurrentUrl().contains("cart")
        );
    }

    @Test
    public void verifyCheckoutDisplaysCorrectTotal() {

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
