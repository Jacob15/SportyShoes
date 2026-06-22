package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BaseDriver;
import pages.LoginPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Admin Panel Tests")
public class AdminTests extends BaseDriver {

    private static WebDriver     driver;
    private static WebDriverWait wait;
    private static LoginPage     loginPage;

    // Admin locators
    private final By adminDashboard  = By.id("adminDashboard");
    private final By addProductBtn   = By.id("addProductBtn");
    private final By productNameField= By.id("productName");
    private final By productPriceField= By.id("productPrice");
    private final By productCategory = By.id("productCategory");
    private final By productStock    = By.id("productStock");
    private final By saveProductBtn  = By.id("saveProduct");
    private final By productTable    = By.id("productTable");
    private final By editButtons     = By.cssSelector(".edit-product");
    private final By deleteButtons   = By.cssSelector(".delete-product");
    private final By userListTable   = By.id("userListTable");
    private final By orderListTable  = By.id("orderListTable");
    private final By successToast    = By.cssSelector(".alert-success");

    @BeforeAll
    static void setUp() {
        BaseDriver.initDriver();
        driver    = BaseDriver.driver;
        wait      = new WebDriverWait(driver, Duration.ofSeconds(10));
        loginPage = new LoginPage(driver);

        loginPage.navigate();
        loginPage.login("admin", "admin@123");
    }

    @AfterAll
    static void tearDown() {
        BaseDriver.quitDriver();
    }

    // ─── Dashboard ───────────────────────────────────────────────

    @Test
    @Order(1)
    @DisplayName("TC_ADMIN_01: Admin dashboard is accessible after login")
    void testAdminDashboardAccess() {
        driver.get(BaseDriver.BASE_URL + "/admin");
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(adminDashboard)).isDisplayed(),
                "Admin dashboard should be visible after admin login");
    }

    // ─── Product Management ──────────────────────────────────────

    @Test
    @Order(2)
    @DisplayName("TC_ADMIN_02: Admin can view product list")
    void testViewProductList() {
        driver.get(BaseDriver.BASE_URL + "/admin/products");
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(productTable)).isDisplayed(),
                "Product management table should be visible");
    }

    @Test
    @Order(3)
    @DisplayName("TC_ADMIN_03: Admin can add a new product")
    void testAddNewProduct() {
        driver.get(BaseDriver.BASE_URL + "/admin/products");
        driver.findElement(addProductBtn).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(productNameField))
                .sendKeys("Test Running Shoe X");
        driver.findElement(productPriceField).sendKeys("2999");
        driver.findElement(productCategory).sendKeys("Running");
        driver.findElement(productStock).sendKeys("50");
        driver.findElement(saveProductBtn).click();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(successToast)).isDisplayed(),
                "Success notification should appear after adding a product");
    }

    @Test
    @Order(4)
    @DisplayName("TC_ADMIN_04: Admin can edit an existing product")
    void testEditExistingProduct() {
        driver.get(BaseDriver.BASE_URL + "/admin/products");
        java.util.List<WebElement> editBtns = driver.findElements(editButtons);
        assertFalse(editBtns.isEmpty(), "At least one product should exist to edit");

        editBtns.get(0).click();
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(productNameField));
        nameField.clear();
        nameField.sendKeys("Updated Shoe Name");
        driver.findElement(saveProductBtn).click();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(successToast)).isDisplayed(),
                "Success notification should appear after editing a product");
    }

    @Test
    @Order(5)
    @DisplayName("TC_ADMIN_05: Admin can delete a product")
    void testDeleteProduct() {
        driver.get(BaseDriver.BASE_URL + "/admin/products");
        java.util.List<WebElement> deleteBtns = driver.findElements(deleteButtons);
        assertFalse(deleteBtns.isEmpty(), "At least one product must exist to test delete");

        int countBefore = deleteBtns.size();
        deleteBtns.get(0).click();

        // Confirm delete dialog if present
        try {
            driver.switchTo().alert().accept();
        } catch (Exception ignored) { }

        driver.get(BaseDriver.BASE_URL + "/admin/products");
        int countAfter = driver.findElements(deleteButtons).size();
        assertTrue(countAfter < countBefore, "Product count should decrease after deletion");
    }

    // ─── User Management ─────────────────────────────────────────

    @Test
    @Order(6)
    @DisplayName("TC_ADMIN_06: Admin can view registered users")
    void testViewUserList() {
        driver.get(BaseDriver.BASE_URL + "/admin/users");
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(userListTable)).isDisplayed(),
                "User management table should be visible to admin");
    }

    // ─── Order Management ────────────────────────────────────────

    @Test
    @Order(7)
    @DisplayName("TC_ADMIN_07: Admin can view all placed orders")
    void testViewOrderList() {
        driver.get(BaseDriver.BASE_URL + "/admin/orders");
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(orderListTable)).isDisplayed(),
                "Order management table should be visible to admin");
    }

    // ─── Access Control ──────────────────────────────────────────

    @Test
    @Order(8)
    @DisplayName("TC_ADMIN_08: Non-admin user cannot access admin panel")
    void testNonAdminAccessBlocked() {
        // Log in as regular user
        driver.get(BaseDriver.BASE_URL + "/logout");
        loginPage.navigate();
        loginPage.login("testuser@sportyshoes.com", "User@123");

        driver.get(BaseDriver.BASE_URL + "/admin");
        String url = driver.getCurrentUrl();
        assertFalse(url.contains("/admin"),
                "Regular user should be redirected away from the admin panel");
    }
}
