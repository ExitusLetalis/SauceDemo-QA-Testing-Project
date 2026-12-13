package Tests;

import Base.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage();

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products"
        );
    }

    @Test
    public void invalidPasswordTest() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username and password do not match"
                )
        );
    }

    @Test
    public void lockedOutUserTest() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "locked out"
                )
        );
    }

    @Test
    public void emptyUsernameTest() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username is required"
                )
        );
    }

    @Test
    public void emptyPasswordTest() {

        LoginPage loginPage = new LoginPage();

        loginPage.login("standard_user", "");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(
                        "Password is required"
                )
        );
    }
}

