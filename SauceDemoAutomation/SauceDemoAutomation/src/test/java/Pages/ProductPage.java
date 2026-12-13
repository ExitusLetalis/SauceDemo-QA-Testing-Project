package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BaseTest {

    @FindBy(className = "inventory_details_name")
    WebElement productName;

    @FindBy(className = "inventory_details_desc")
    WebElement productDescription;

    @FindBy(className = "inventory_details_price")
    WebElement productPrice;

    @FindBy(css = ".inventory_details button")
    WebElement addToCartButton;

    @FindBy(id = "back-to-products")
    WebElement backToProductsButton;

    public ProductPage() {
        PageFactory.initElements(driver, this);
    }

    public String getProductName() {
        return driver.findElement(
                By.className("inventory_details_name")
        ).getText();
    }

    public String getProductDescription() {
        return driver.findElement(
                By.className("inventory_details_desc")
        ).getText();
    }

    public String getProductPrice() {
        return driver.findElement(
                By.className("inventory_details_price")
        ).getText();
    }

    public void addToCart() {
        addToCartButton.click();
    }

    public void backToProducts() {
        backToProductsButton.click();
    }
}