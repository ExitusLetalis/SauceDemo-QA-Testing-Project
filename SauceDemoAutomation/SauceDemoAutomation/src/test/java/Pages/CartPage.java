package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BaseTest {

    @FindBy(className = "cart_item")
    List<WebElement> cartItems;

    @FindBy(className = "cart_quantity")
    List<WebElement> quantities;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    WebElement continueShoppingButton;

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    public int getCartItemCount() {
        return driver.findElements(By.className("cart_item")).size();
    }

    public String getFirstProductName() {
        return driver.findElement(
                By.className("inventory_item_name")
        ).getText();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }

    public void clickContinueShopping() {
        continueShoppingButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBe(
                By.className("title"), "Products"
        ));
    }

    public String getContinueShoppingButtonInfo() {
        return continueShoppingButton.getAttribute("outerHTML");
    }

    public void removeFirstProduct() {
        driver.findElements(
                By.cssSelector(".cart_item button")
        ).get(0).click();
    }
}
