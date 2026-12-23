
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(className = "complete-header")
    private WebElement confirmationMessage;

    @FindBy(className = "summary_total_label")
    private WebElement totalPrice;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        waitForVisibility(firstNameField);
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        waitForVisibility(lastNameField);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        waitForVisibility(postalCodeField);
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    // Keeps checkout information entry together as one page action.
    public void fillCheckoutInformation(
            String firstName,
            String lastName,
            String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        waitForClickability(continueButton);
        continueButton.click();
    }

    public void clickFinish() {
        waitForClickability(finishButton);
        finishButton.click();
        waitForVisibility(confirmationMessage);
    }

    public void clickCancel() {
        waitForClickability(cancelButton);
        cancelButton.click();
    }

    public String getConfirmationMessage() {
        waitForVisibility(confirmationMessage);
        return confirmationMessage.getText();
    }

    public String getTotalPrice() {
        waitForVisibility(totalPrice);
        return totalPrice.getText();
    }

    public String getErrorMessage() {
        waitForVisibility(errorMessage);
        return errorMessage.getText();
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

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
