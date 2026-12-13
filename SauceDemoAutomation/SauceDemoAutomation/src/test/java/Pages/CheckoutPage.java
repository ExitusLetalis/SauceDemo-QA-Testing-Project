package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BaseTest {

    @FindBy(id = "first-name")
    WebElement firstNameField;

    @FindBy(id = "last-name")
    WebElement lastNameField;

    @FindBy(id = "postal-code")
    WebElement postalCodeField;

    @FindBy(id = "continue")
    WebElement continueButton;

    @FindBy(id = "finish")
    WebElement finishButton;

    @FindBy(id = "cancel")
    WebElement cancelButton;

    @FindBy(className = "complete-header")
    WebElement confirmationMessage;

    @FindBy(className = "summary_total_label")
    WebElement totalPrice;

    @FindBy(css = "[data-test='error']")
    WebElement errorMessage;

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    public void fillCheckoutInformation(
            String firstName,
            String lastName,
            String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        continueButton.click();
    }

    public void clickFinish() {
        finishButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }

    public String getTotalPrice() {
        return totalPrice.getText();
    }

    public String getErrorMessage() {
        return driver.findElement(
                By.cssSelector("[data-test='error']")
        ).getText();
    }

    public String getFirstNameValue() {
        return firstNameField.getAttribute("value");
    }

    public String getLastNameValue() {
        return lastNameField.getAttribute("value");
    }

    public String getPostalCodeValue() {
        return postalCodeField.getAttribute("value");
    }

    public boolean isFinishButtonEnabled() {
        return finishButton.isEnabled();
    }
}