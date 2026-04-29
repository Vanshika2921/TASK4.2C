package sit707_week4;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginFormTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://www.bunnings.com.au/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Empty + Empty
    @Test
    public void testEmptyUsernameAndPassword() {
        clickLoginButton();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username-error-message"))).isDisplayed()
        );

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error-message"))).isDisplayed()
        );
    }

    // Invalid + Invalid
    @Test
    public void testWrongUsernameWrongPassword() {
        enterUsername("wrong@email.com");
        enterPassword("wrong123");
        clickLoginButton();

        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // Valid + Invalid
    @Test
    public void testCorrectUsernameWrongPassword() {
        enterUsername("vanshikadhawan587@gmail.com");
        enterPassword("wrong123");
        clickLoginButton();

        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // Valid + Empty
    @Test
    public void testCorrectUsernameEmptyPassword() {
        enterUsername("vanshikadhawan587@gmail.com");
        clickLoginButton();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error-message"))).isDisplayed()
        );
    }

    // Empty + Valid
    @Test
    public void testEmptyUsernameCorrectPassword() {
        enterPassword("abc");
        clickLoginButton();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username-error-message"))).isDisplayed()
        );
    }

    // Valid + Valid
    @Test
    public void testSuccessfulLogin() {
        enterUsername("vanshikadhawan587@gmail.com");
        enterPassword("abc");
        clickLoginButton();

        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login")));
        Assert.assertFalse(driver.getCurrentUrl().contains("login"));
    }

    // Empty + Invalid
    @Test
    public void testEmptyUsernameInvalidPassword() {
        enterPassword("wrong123");
        clickLoginButton();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username-error-message"))).isDisplayed()
        );
    }

    // Invalid + Empty
    @Test
    public void testInvalidUsernameEmptyPassword() {
        enterUsername("wrong@email.com");
        clickLoginButton();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password-error-message"))).isDisplayed()
        );
    }

    // Invalid + Valid
    @Test
    public void testInvalidUsernameCorrectPassword() {
        enterUsername("wrong@email.com");
        enterPassword("abc");
        clickLoginButton();

        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    private void enterUsername(String username) {
        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username"))
        );
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    private void enterPassword(String password) {
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    private void clickLoginButton() {
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login-submit"))
        );
        loginButton.click();
    }
}