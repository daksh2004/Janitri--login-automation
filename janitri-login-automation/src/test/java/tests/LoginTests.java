package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void init() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty.");
    }

    @Test(priority = 2)
    public void testPasswordMaskedbutton() {
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked by default.");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible after toggle.");
    }

    @Test(priority = 3)
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterUserId("wrong@email.com");
        loginPage.enterPassword("wrongpassword");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.toLowerCase().contains("invalid") || !error.isEmpty(), "Expected an error message.");
    }

    @Test(priority = 4)
    public void testElementsPresent() {
        Assert.assertTrue(loginPage.isElementPresent(By.id("email")), "User ID input is missing.");
        Assert.assertTrue(loginPage.isElementPresent(By.id("password")), "Password input is missing.");
        Assert.assertTrue(loginPage.isElementPresent(By.cssSelector("button[type='submit']")), "Login button is missing.");
        Assert.assertTrue(loginPage.isElementPresent(By.cssSelector("button.MuiButtonBase-root svg")), "Password visibility toggle icon is missing.");
    }
}