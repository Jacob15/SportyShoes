package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By navLoginLink    = By.linkText("log in");
    private final By navRegisterLink = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/nav/ul/li[4]/button");
    private final By navCartLink     = By.xpath("//button[contains(text(),'cart')]");
    private final By acceptTrackingButton = By.xpath("/html/body/div[1]/div[3]/div[1]/div[1]/div/div/div/div/div[2]/div/div/div[2]/div[1]/button/span");
    private final By searchBox       = By.xpath("//input[@placeholder='Search']");
    private final By searchButton    = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/div/div[2]/div[1]/div");
    private final By productCards    = By.xpath("//*[@id=\"collection-wayfinding-13252\"]/section/section/div[2]/div[1]/a/div[2]/div");
    private final By navBrandLogo    = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/div/a");
    private final By categoryLinks   = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/div/ul");
    private final By featuredSection = By.xpath("//*[@id=\"__next\"]/div[3]/div[1]/div[3]/div/header/div/div/div[2]/a[1]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigate() {
        driver.get(BaseDriver.BASE_URL);
        try{
        	wait.until(ExpectedConditions.visibilityOfElementLocated(acceptTrackingButton));
        	driver.findElement(acceptTrackingButton).click();
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Element failed to render within timeframe. Taking screenshot...");
        }

		

		}

    

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(navLoginLink)).click();
    }

    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(navRegisterLink)).click();
    }

    public void clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(navCartLink)).click();
    }

    public void searchProduct(String keyword) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }

    public boolean isProductCardDisplayed() {
        return !driver.findElements(productCards).isEmpty();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isFeaturedSectionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(featuredSection)).isDisplayed();
    }

    public boolean isLogoVisible() {
        return driver.findElement(navBrandLogo).isDisplayed();
    }

    public int getCategoryCount() {
        return driver.findElements(categoryLinks).size();
    }
}
