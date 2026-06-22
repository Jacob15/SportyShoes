package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItems       = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/div[1]/div[2]/div/div/div/div/div/div/div[2]/div[1]/div[1]/div[1]/a/span");
    private final By removeButtons   = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/div[1]/div[2]/div/div/div/div/div/div/div[2]/div[1]/div[2]/button/svg");
    private final By totalAmount     = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/aside/div[1]/div/div/div[7]/div[1]/span[2]/span/strong");
    private final By checkoutButton  = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/aside/div[3]/div/button");
    private final By emptyCartMsg    = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/div/p");
    private final By cartBadge       = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[1]/div/div/header/div/div/div[2]/a[2]/div/span");
    private final By continueShopping = By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div/div/div[3]/main/div/div[3]/a");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigate() {
        driver.get(BaseDriver.BASE_URL + "/cart");
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount)).getText();
    }

    public void removeItem(int index) {
        List<WebElement> buttons = driver.findElements(removeButtons);
        if (index < buttons.size()) {
            buttons.get(index).click();
        }
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMsg)).isDisplayed();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShopping).click();
    }
}
