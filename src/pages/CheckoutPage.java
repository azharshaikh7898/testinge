package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By confirmationHeader = By.className("complete-header");
    private final By checkoutError = By.cssSelector("h3[data-test='error']");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        WebElement first = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        WebElement last = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput));
        WebElement zip = wait.until(ExpectedConditions.visibilityOfElementLocated(postalCodeInput));

        fillInput(first, firstName, "First name");
        fillInput(last, lastName, "Last name");
        fillInput(zip, postalCode, "Postal code");
    }

    private void fillInput(WebElement element, String value, String fieldName) {
        element.click();
        element.clear();
        element.sendKeys(value);

        String domValue = element.getDomProperty("value");
        if (!value.equals(domValue)) {
            String setValueScript = "arguments[0].value = arguments[1];"
                    + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                    + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));";
            ((JavascriptExecutor) driver).executeScript(setValueScript, element, value);
        }

        if (!value.equals(element.getDomProperty("value"))) {
            throw new AssertionError(fieldName + " was not populated in checkout form");
        }
    }

    public void continueToOverview() {
        WebElement continueBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(continueButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", continueBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        try {
            new WebDriverWait(driver, java.time.Duration.ofSeconds(4))
                    .until(ExpectedConditions.urlContains("checkout-step-two"));
            return;
        } catch (TimeoutException ignored) {
            WebElement postal = wait.until(ExpectedConditions.visibilityOfElementLocated(postalCodeInput));
            postal.sendKeys(Keys.ENTER);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);
        }

        try {
            wait.until(ExpectedConditions.urlContains("checkout-step-two"));
        } catch (TimeoutException ex) {
            String errorText = driver.findElements(checkoutError).isEmpty()
                    ? "Unknown checkout validation error"
                    : driver.findElement(checkoutError).getText();
            throw new AssertionError("Unable to continue checkout: " + errorText, ex);
        }
    }

    public void finishOrder() {
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
        WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(finishButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", finish);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", finish);
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeader)).getText();
    }
}
