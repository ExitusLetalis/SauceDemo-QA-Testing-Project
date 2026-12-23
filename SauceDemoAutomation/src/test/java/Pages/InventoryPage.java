
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_img img")
    private List<WebElement> productImages;

    @FindBy(css = ".inventory_item button")
    private List<WebElement> productButtons;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCart;

    public InventoryPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        waitForUrlContains("inventory.html");

        return wait.until(driver ->
                driver.findElement(By.className("title")).getText()
        );
    }

    public int getProductCount() {
        return products.size();
    }

    public void openShoppingCart() {
        waitForClickability(shoppingCart);
        shoppingCart.click();
    }

    public String getCartBadge() {
        List<WebElement> badges =
                driver.findElements(org.openqa.selenium.By.className("shopping_cart_badge"));

        if (badges.isEmpty()) {
            return "0";
        }

        return badges.get(0).getText();
    }

    public void addProductToCart(int index) {
        waitForClickability(productButtons.get(index));
        productButtons.get(index).click();
    }

    public void addAllProductsToCart() {

        int productCount = getProductCount();

        for (int i = 0; i < productCount; i++) {

            List<WebElement> availableButtons =
                    driver.findElements(
                            org.openqa.selenium.By.cssSelector(
                                    "button[data-test^='add-to-cart']"
                            )
                    );

            if (!availableButtons.isEmpty()) {
                waitForClickability(availableButtons.get(0));
                availableButtons.get(0).click();
            }
        }
    }

    public void addFirstProductToCart() {
        addProductToCart(0);
    }

    public void removeFirstProductFromCart() {
        List<WebElement> buttons =
                driver.findElements(
                        org.openqa.selenium.By.cssSelector(
                                ".inventory_item button"
                        )
                );

        waitForClickability(buttons.get(0));
        buttons.get(0).click();
    }

    public String getFirstProductButtonText() {
        return productButtons.get(0).getText();
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement element : productNames) {
            names.add(element.getText());
        }

        return names;
    }

    public List<String> getProductImageSources() {

        List<String> sources = new ArrayList<>();

        for (WebElement image : productImages) {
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

        for (WebElement element : productPrices) {
            String price = element.getText().replace("$", "");
            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    public void openFirstProduct() {
        waitForClickability(productNames.get(0));
        productNames.get(0).click();
    }

    public void openProduct(int index) {
        waitForClickability(productNames.get(index));
        productNames.get(index).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
