
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginWithValidCredentials() {

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void verifyLoginDisplaysErrorForInvalidPassword() {

        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username and password do not match"
                )
        );
    }

    @Test
    public void verifyLoginIsRejectedForLockedOutUser() {

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("locked out")
        );
    }

    @Test
    public void verifyLoginRequiresUsername() {

        loginPage.login("", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Username is required")
        );
    }

    @Test
    public void verifyLoginRequiresPassword() {

        loginPage.login("standard_user", "");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Password is required")
        );
    }
}
