package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    
    private final By emailField      = By.id("email");
    private final By acceptCheckbox   = By.xpath("//*[@id=\"__next\"]/div/div[5]/div/div[2]/div/astro-island/div/div/div[2]/form/div[2]/div[2]/div/label/input");
    private final By passwordField   = By.id("password");
    private final By continueButton  = By.xpath("//*[@id=\"two-step-form-button\"]");
    private final By submitButton    = By.xpath("//*[@id=\"two-step-form-button\"]");
    private final By successMessage  = By.id("successMsg");
    private final By errorMessage    = By.xpath("//*[@id=\"__next\"]/div/div[5]/div/div[2]/div/astro-island/div/div/div[2]/div");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigate() {
        driver.get(BaseDriver.BASE_URL + "/account-login");
    }
    public void fillRegistrationForm(String firstname, String lastname, String email, String password, String phone) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
		driver.findElement(acceptCheckbox).click();
		driver.findElement(continueButton).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
	}

    public void enterUsernameAndPassword(
                                     String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(acceptCheckbox).click();
        driver.findElement(continueButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        
        driver.findElement(passwordField).sendKeys(password);
        
       
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty()
                && driver.findElement(errorMessage).isDisplayed();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

    public WebElement getPasswordField() {
        return driver.findElement(passwordField);
    }
}
