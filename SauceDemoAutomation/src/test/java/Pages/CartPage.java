
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(css = ".cart_item button")
    private List<WebElement> removeButtons;

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public String getFirstProductName() {
        waitForVisibility(productNames.get(0));
        return productNames.get(0).getText();
    }

    public void clickCheckout() {
        waitForClickability(checkoutButton);
        checkoutButton.click();
    }

    public void clickContinueShopping() {
        waitForClickability(continueShoppingButton);
        continueShoppingButton.click();
        waitForUrlContains("inventory.html");
    }

    public String getContinueShoppingButtonInfo() {
        return continueShoppingButton.getAttribute("outerHTML");
    }

    public void removeFirstProduct() {
        waitForClickability(removeButtons.get(0));
        removeButtons.get(0).click();
    }
}
