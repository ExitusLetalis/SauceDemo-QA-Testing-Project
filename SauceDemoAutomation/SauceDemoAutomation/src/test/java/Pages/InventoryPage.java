package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BaseTest {

    @FindBy(className = "title")
    WebElement pageTitle;

    @FindBy(className = "inventory_item")
    List<WebElement> products;

    @FindBy(className = "inventory_item_name")
    List<WebElement> productNames;

    @FindBy(className = "inventory_item_img")
    List<WebElement> productImages;

    @FindBy(className = "product_sort_container")
    WebElement sortDropdown;

    @FindBy(className = "shopping_cart_link")
    WebElement shoppingCart;

    public InventoryPage() {
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")
                )
        );

        return title.getText();
    }

    public int getProductCount() {
        return driver.findElements(By.className("inventory_item")).size();
    }

    public void openShoppingCart() {
        shoppingCart.click();
    }

    public String getCartBadge() {
        List<WebElement> badges =
                driver.findElements(By.className("shopping_cart_badge"));

        if (badges.isEmpty()) {
            return "0";
        }

        return badges.get(0).getText();
    }

    public void addProductToCart(int index) {
        List<WebElement> buttons =
                driver.findElements(By.cssSelector(".inventory_item button"));

        buttons.get(index).click();
    }

    public void addAllProductsToCart() {

        int productCount = getProductCount();

        for (int i = 0; i < productCount; i++) {

            List<WebElement> buttons =
                    driver.findElements(By.cssSelector(".inventory_item button"));

            if (buttons.get(i).getText().equals("Add to cart")) {
                buttons.get(i).click();
            }
        }
    }

    public void addFirstProductToCart() {
        addProductToCart(0);
    }

    public void removeFirstProductFromCart() {

        List<WebElement> buttons =
                driver.findElements(By.cssSelector(".inventory_item button"));

        buttons.get(0).click();
    }

    public String getFirstProductButtonText() {

        return driver.findElements(
                By.cssSelector(".inventory_item button")
        ).get(0).getText();
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(By.className("inventory_item_name"));

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    public List<String> getProductImageSources() {

        List<String> sources = new ArrayList<>();

        List<WebElement> images =
                driver.findElements(By.cssSelector(".inventory_item_img img"));

        for (WebElement image : images) {
            sources.add(image.getAttribute("src"));
        }

        return sources;
    }

    public void selectSorting(String sortingOption) {

        Select select = new Select(sortDropdown);
        select.selectByValue(sortingOption);
    }

    public List<Double> getProductPrices() {

        List<Double> prices = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(By.className("inventory_item_price"));

        for (WebElement element : elements) {

            String price = element.getText().replace("$", "");
            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public void openFirstProduct() {
        driver.findElements(By.className("inventory_item_name")).get(0).click();
    }

    public void openProduct(int index) {
        driver.findElements(By.className("inventory_item_name")).get(index).click();
    }
}
