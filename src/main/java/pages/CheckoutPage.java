package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By firstNameField = By.xpath("//*[@id=\"shippingAddress-firstName\"]");
    private final By lastNameField  = By.xpath("//*[@id=\"shippingAddress-lastName\"]");
    private final By streetField    = By.xpath("//*[@id=\"shippingAddress-address1\"]");
    private final By landmarkField  = By.xpath("//*[@id=\"shippingAddress-address2\"]");
    private final By cityField      = By.xpath("//*[@id=\"shippingAddress-city\"]");
    private final By stateField     = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/main/div/div[2]/div/div[3]/div/div/form/div/div/div[7]/span/div[1]/div[1]/div[1]");
    private final By zipField       = By.xpath("//*[@id=\"shippingAddress-zipcode\"]");
    private final By phoneField     = By.xpath("//*[@id=\"shippingAddress-phoneNumber\"]");
    private final By nextBtn        = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/main/div/div[2]/div/div[3]/div/div/div[6]/button");
    private final By nextBtn2		=By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/main/div/div[3]/div/div[3]/div/div/div/button");
    
    //private final By countrySelect  = By.id("country");
    private final By paymentMethod  = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/main/div/div[4]/div/div[3]/div/div/div[1]/div[3]/div/div[1]/button");
    private final By cardNumber     = By.xpath("//*[@id=\"adyen-checkout-encryptedCardNumber-1782048348440\"]");
    private final By expiryDate     = By.id("//*[@id=\"adyen-checkout-encryptedExpiryDate-1782048348441\"]");
    private final By cvv            = By.id("//*[@id=\"adyen-checkout-encryptedSecurityCode-1782048348442\"]");
    private final By placeOrderBtn  = By.id("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/main/div/div[4]/div/div[3]/div/div/div[3]/button");
    private final By orderConfirmId = By.id("orderConfirmationId");
    private final By orderTotal     = By.id("orderTotal");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigate() {
        driver.get(BaseDriver.BASE_URL + "/checkout");
    }

    public void fillShippingAddress(String street, String city, String state, String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(streetField)).sendKeys(street);
        driver.findElement(cityField).sendKeys(city);
        new Select(driver.findElement(stateField)).selectByVisibleText(state);
        driver.findElement(zipField).sendKeys(zip);
        driver.findElement(nextBtn).click();
        driver.findElement(nextBtn2).click();
       // new Select(driver.findElement(countrySelect)).selectByVisibleText("India");
    }

    public void selectPaymentMethod() {
        driver.findElement(paymentMethod).click();
    }

    public void fillCardDetails(String number, String expiry, String cvvCode) {
        driver.findElement(cardNumber).sendKeys(number);
        driver.findElement(expiryDate).sendKeys(expiry);
        driver.findElement(cvv).sendKeys(cvvCode);
    }

    public void clickPlaceOrder() {
        driver.findElement(placeOrderBtn).click();
    }

    public boolean isOrderConfirmed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmId)).isDisplayed();
    }

    public String getOrderId() {
        return driver.findElement(orderConfirmId).getText();
    }

    public String getOrderTotal() {
        return driver.findElement(orderTotal).getText();
    }
}
