package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPage extends BaseTest {

    @FindBy(id = "react-burger-menu-btn")
    WebElement menuButton;

    @FindBy(id = "react-burger-cross-btn")
    WebElement closeMenuButton;

    @FindBy(id = "inventory_sidebar_link")
    WebElement allItemsLink;

    @FindBy(id = "about_sidebar_link")
    WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutLink;

    @FindBy(id = "reset_sidebar_link")
    WebElement resetAppStateLink;

    public MenuPage() {
        PageFactory.initElements(driver, this);
    }

    public void openMenu() {
        menuButton.click();
    }

    public void closeMenu() {
        closeMenuButton.click();
    }

    public void clickAllItems() {
        allItemsLink.click();
    }

    public void clickAbout() {
        aboutLink.click();
    }

    public void clickLogout() {
        logoutLink.click();
    }

    public void clickResetAppState() {
        resetAppStateLink.click();
    }

    public boolean isMenuOpen() {
        return !driver.findElements(
                By.id("inventory_sidebar_link")
        ).isEmpty();
    }
}