
package Tests;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class BugDetectionTest extends BaseTest {

    private void loginAsProblemUser() {
        driver.findElement(By.id("user-name"))
                .sendKeys("problem_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_list")));
    }

    @Test
    public void verifyAboutNavigationForProblemUser() {

        loginAsProblemUser();

        driver.findElement(By.id("react-burger-menu-btn"))
                .click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement aboutLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("about_sidebar_link")));

        aboutLink.click();

        wait.until(ExpectedConditions.urlContains("saucelabs.com"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucelabs.com"),
                "About navigation did not open the Sauce Labs website.");
    }

    @Test
    public void verifyAllProductsCanBeAddedToCart() {

        loginAsProblemUser();

        List<WebElement> addButtons = driver.findElements(
                By.cssSelector("button[data-test^='add-to-cart']"));

        int expectedProducts = addButtons.size();

        for (int i = 0; i < expectedProducts; i++) {
            driver.findElements(
                            By.cssSelector("button[data-test^='add-to-cart']"))
                    .get(0).click();
        }

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement cartBadge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("shopping_cart_badge")));

        Assert.assertEquals(
                cartBadge.getText(),
                String.valueOf(expectedProducts),
                "Not all products could be added to the cart.");
    }

    @Test
    public void verifyProductCanBeRemovedFromCart() {

        loginAsProblemUser();

        driver.findElement(
                        By.cssSelector("button[data-test^='add-to-cart']"))
                .click();

        driver.findElement(By.className("shopping_cart_link"))
                .click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("cart_list")));

        driver.findElement(
                        By.cssSelector("button[data-test^='remove']"))
                .click();

        List<WebElement> cartItems = driver.findElements(
                By.className("cart_item"));

        Assert.assertEquals(
                cartItems.size(),
                0,
                "The product was not removed from the cart.");
    }

    @Test
    public void verifyProblemUserCanEnterLastName() {

        loginAsProblemUser();

        driver.findElement(
                        By.cssSelector("button[data-test^='add-to-cart']"))
                .click();

        driver.findElement(By.className("shopping_cart_link"))
                .click();

        driver.findElement(By.id("checkout"))
                .click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement firstName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first-name")));

        WebElement lastName = driver.findElement(
                By.id("last-name"));

        WebElement postalCode = driver.findElement(
                By.id("postal-code"));

        firstName.sendKeys("Test");
        lastName.sendKeys("User");
        postalCode.sendKeys("11000");

        Assert.assertEquals(
                lastName.getAttribute("value"),
                "User",
                "Problem user cannot enter a last name in checkout.");
    }
}

