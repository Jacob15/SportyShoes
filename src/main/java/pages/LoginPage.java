package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By navLoginLink    = By.linkText("log in");
    private final By usernameField   = By.xpath("//*[@id=\"username\"]");
    private final By termsCheckbox   = By.xpath("//*[@id=\"__next\"]/div/div[5]/div/div[2]/div/astro-island/div/div/div[2]/form/div[2]/div[2]/div/label/input");
    private final By continueButton  = By.xpath("//*[@id=\"two-step-form-button\"]");
    private final By acceptTrackingButton = By.xpath("//*[@id=\"glass-gdpr-default-consent-accept-button\"]/span");
    private final By passwordField   = By.xpath("//*[@id=\"password\"]");
    private final By loginButton     = By.xpath("//*[@id=\"login-submit-button\"]");
    private final By errorMessage    = By.xpath("//*[@id=\"password--error\"]");
    private final By forgotPassword  = By.xpath("//*[@id=\"login-forgot-password-button\"]/span");
    private final By registerLink    = By.xpath("//*[@id=\"__next\"]/div/div[4]/div/header/div/nav/ul/li[4]/button");
    private final By dashboardHeader = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/nav/ul/li[5]/a");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigate() {
        
        
        try{
        	driver.get(BaseDriver.BASE_URL);
        	wait.until(ExpectedConditions.visibilityOfElementLocated(acceptTrackingButton));
        	driver.findElement(acceptTrackingButton).click();
        	System.out.println("Accept tracking button clicked successfully.");
        	

        	        	
        	
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Element failed to render within timeframe. Taking screenshot...");
        }
        try {
        	wait.until(ExpectedConditions.visibilityOfElementLocated(navLoginLink));
        	driver.findElement(navLoginLink).click();
        	System.out.println("Login link clicked successfully.");
        	} catch (org.openqa.selenium.TimeoutException e) {
				System.out.println("Login link failed to render within timeframe. Taking screenshot...");
			}
        
    
    }

    public void enterUsername(String username) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        field.clear();
        field.sendKeys(username);
        driver.findElement(termsCheckbox).click(); // Click the terms checkbox after entering the username
        
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isDashboardVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader)).isDisplayed();
    }

    public void clickForgotPassword() {
        driver.findElement(forgotPassword).click();
    }

    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }
}
