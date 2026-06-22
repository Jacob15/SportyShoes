package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productTitle    = By.xpath("//*[@id=\"main-content\"]/div[2]/div[2]/div[1]/div[2]/h1");
    private final By productPrice    = By.xpath("//*[@id=\"main-content\"]/div[2]/div[2]/div[1]/div[2]/div[2]/div/div/div/span[2]");
    private final By productImage    = By.xpath("//*[@id=\"pdp-gallery-desktop-grid-container\"]/div[2]/div/button/div/div/picture/img");
    private final By sizeDropdown    = By.xpath("//*[@id=\"size-selector-sizes-container\"]/button[2]");
    private final By addToCartBtn    = By.xpath("//*[@id=\"add-to-bag\"]/button[1]");
    private final By quantityField   = By.id("quantity");
    private final By productRating   = By.xpath("//*[@id=\":r0:\"]/div/div/div/div/div[1]/div/div");
    private final By reviewSection   = By.xpath("//*[@id=\":r0:\"]/div/div/div/div/div[4]/ul/li[1]/text()");
    private final By addToWishlist   = By.xpath("//*[@id=\"add-to-bag\"]/button[2]");
    private final By stockStatus     = By.id("stockStatus");
    private final By breadcrumb      = By.cssSelector(".breadcrumb");
    private final By filterCategory  = By.cssSelector(".filter-category");
    private final By sortDropdown    = By.id("sortBy");
    private final By productList     = By.cssSelector(".product-item");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToProduct(String productId) {
        driver.get(BaseDriver.BASE_URL + "/germany-home-jersey-1994/" + productId+".html");
    }

    public void navigateToCategory(String category) {
        driver.get(BaseDriver.BASE_URL + "/category/" + category);
    }

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText();
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    public void selectSize() {
        driver.findElement(sizeDropdown).click();
    }

    public void setQuantity(String qty) {
        WebElement qtyField = driver.findElement(quantityField);
        qtyField.clear();
        qtyField.sendKeys(qty);
    }

    public void clickAddToCart() {
        driver.findElement(addToCartBtn).click();
    }

    public boolean isProductImageVisible() {
        return driver.findElement(productImage).isDisplayed();
    }

    public boolean isStockAvailable() {
        return driver.findElement(stockStatus).getText().contains("In Stock");
    }

    public void clickAddToWishlist() {
        driver.findElement(addToWishlist).click();
    }

    public void sortBy(String option) {
        new Select(driver.findElement(sortDropdown)).selectByVisibleText(option);
    }

    public List<WebElement> getProductList() {
        return driver.findElements(productList);
    }

    public int getProductCount() {
        return driver.findElements(productList).size();
    }

    public boolean isBreadcrumbVisible() {
        return driver.findElement(breadcrumb).isDisplayed();
    }
}
