
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BasePage {

    @FindBy(className = "inventory_details_name")
    private WebElement productName;

    @FindBy(className = "inventory_details_desc")
    private WebElement productDescription;

    @FindBy(className = "inventory_details_price")
    private WebElement productPrice;

    @FindBy(css = ".inventory_details button")
    private WebElement addToCartButton;

    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;

    public ProductPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getProductName() {
        waitForVisibility(productName);
        return productName.getText();
    }

    public String getProductDescription() {
        waitForVisibility(productDescription);
        return productDescription.getText();
    }

    public String getProductPrice() {
        waitForVisibility(productPrice);
        return productPrice.getText();
    }

    public void addToCart() {
        waitForClickability(addToCartButton);
        addToCartButton.click();
    }

    public void backToProducts() {
        waitForClickability(backToProductsButton);
        backToProductsButton.click();
        waitForUrlContains("inventory.html");
    }
}
