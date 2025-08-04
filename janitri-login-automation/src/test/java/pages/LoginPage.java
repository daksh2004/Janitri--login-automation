package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By userIdInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By passwordToggleIcon = By.cssSelector("button.MuiButtonBase-root svg");
    private By errorMsg = By.cssSelector(".MuiFormHelperText-root");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUserId(String userId) {
        WebElement emailElement = wait.until(ExpectedConditions.visibilityOfElementLocated(userIdInput));
        emailElement.clear();
        emailElement.sendKeys(userId);
    }

    public void enterPassword(String password) {
        WebElement passElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passElement.clear();
        passElement.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isLoginButtonEnabled() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(loginButton)).isEnabled();
    }

    public boolean isPasswordMasked() {
        String type = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).getAttribute("type");
        return "password".equals(type);
    }

    public void togglePasswordVisibility() {
        wait.until(ExpectedConditions.elementToBeClickable(passwordToggleIcon)).click();
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    public boolean isElementPresent(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
