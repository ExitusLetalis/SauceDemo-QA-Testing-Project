
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AccountBehaviourTest extends BaseTest {

    // Different account types are used to compare application behaviour.
    @DataProvider(name = "validAccounts")
    public Object[][] validAccounts() {

        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"},
                {"error_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "validAccounts")
    public void verifyInventoryAccessForValidAccounts(
            String username,
            String password) {

        loginPage.login(username, password);

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products",
                "Account could not access the inventory page: " + username
        );
    }

    @DataProvider(name = "imageAccounts")
    public Object[][] imageAccounts() {

        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "imageAccounts")
    public void verifyAllProductImagesAreUnique(
            String username,
            String password) {

        loginPage.login(username, password);

        List<String> imageSources =
                inventoryPage.getProductImageSources();

        long uniqueCount = imageSources.stream()
                .distinct()
                .count();

        Assert.assertEquals(
                uniqueCount,
                6,
                "Product images are not unique for account: " + username
        );
    }

    @DataProvider(name = "sortingAccounts")
    public Object[][] sortingAccounts() {

        return new Object[][]{
                {"problem_user", "secret_sauce"},
                {"visual_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "sortingAccounts")
    public void verifyPriceSortingForDifferentAccounts(
            String username,
            String password) {

        loginPage.login(username, password);

        inventoryPage.selectSorting("lohi");

        List<Double> actualPrices =
                inventoryPage.getProductPrices();

        List<Double> expectedPrices =
                new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Price sorting failed for account: " + username
        );
    }

    @Test
    public void verifyProblemUserProductDetailsMatchSelectedProduct() {

        loginPage.login("problem_user", "secret_sauce");

        String inventoryProductName =
                inventoryPage.getProductNames().get(0);

        inventoryPage.openFirstProduct();

        Assert.assertEquals(
                productPage.getProductName(),
                inventoryProductName,
                "Product details do not match the selected product."
        );
    }
}
