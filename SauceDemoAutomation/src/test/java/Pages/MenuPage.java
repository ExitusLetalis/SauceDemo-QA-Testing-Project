
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPage extends BasePage {

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeMenuButton;

    @FindBy(id = "inventory_sidebar_link")
    private WebElement allItemsLink;

    @FindBy(id = "about_sidebar_link")
    private WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(id = "reset_sidebar_link")
    private WebElement resetAppStateLink;

    public MenuPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void openMenu() {
        waitForClickability(menuButton);
        menuButton.click();
        waitForVisibility(allItemsLink);
    }

    public void closeMenu() {
        waitForClickability(closeMenuButton);
        closeMenuButton.click();
    }

    public void clickAllItems() {
        waitForClickability(allItemsLink);
        allItemsLink.click();
    }

    public void clickAbout() {
        waitForClickability(aboutLink);
        aboutLink.click();
    }

    public void clickLogout() {
        waitForClickability(logoutLink);
        logoutLink.click();
    }

    public void clickResetAppState() {
        waitForClickability(resetAppStateLink);
        resetAppStateLink.click();
    }

    public boolean isMenuOpen() {
        return !driver.findElements(
                By.id("inventory_sidebar_link")
        ).isEmpty();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(By.id("login-button")).isDisplayed();
    }
}
