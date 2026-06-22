package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.BaseDriver;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Login Tests")
public class LoginTests extends BaseDriver {

    private static LoginPage loginPage;

    @BeforeAll
    static void setUp() {
        BaseDriver.initDriver();
        loginPage = new LoginPage(BaseDriver.driver);
    }

    @AfterAll
    static void tearDown() {
        BaseDriver.quitDriver();
    }

    @BeforeEach
    void openLoginPage() {
        loginPage.navigate();
    }

    @Test
    @Order(1)
    @DisplayName("TC_LOGIN_01: Valid admin login redirects to dashboard")
    void testValidAdminLogin() {
        loginPage.login("a.jacobabraham@gmail.com", "Dummy@2026");
        assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible after successful admin login");
    }

    @Test
    @Order(2)
    @DisplayName("TC_LOGIN_02: Valid user login succeeds")
    void testValidUserLogin() {
        loginPage.login("testuser@sportyshoes.com", "User@123");
        assertTrue(loginPage.isDashboardVisible(), "Dashboard should be visible after valid user login");
    }

    @Test
    @Order(3)
    @DisplayName("TC_LOGIN_03: Invalid credentials show error message")
    void testInvalidCredentials() {
        loginPage.login("wrong@email.com", "wrongpassword");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should appear for invalid credentials");
        String errorText = loginPage.getErrorMessage();
        assertFalse(errorText.isBlank(), "Error message text should not be empty");
    }

    @Test
    @Order(4)
    @DisplayName("TC_LOGIN_04: Empty username shows error")
    void testEmptyUsername() {
        loginPage.login("", "password123");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error should appear when username is empty");
    }

    @Test
    @Order(5)
    @DisplayName("TC_LOGIN_05: Empty password shows error")
    void testEmptyPassword() {
        loginPage.login("user@test.com", "");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error should appear when password is empty");
    }

    @Test
    @Order(6)
    @DisplayName("TC_LOGIN_06: Both fields empty shows error")
    void testBothFieldsEmpty() {
        loginPage.login("", "");
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error should appear when both fields are empty");
    }

    @ParameterizedTest
    @CsvSource({
        "admin@sporty.com, wrongpass",
        "invalid@email,    ValidPass@1",
        "user@domain.com,  short"
    })
    @Order(7)
    @DisplayName("TC_LOGIN_07: Multiple invalid credential combinations")
    void testMultipleInvalidLogins(String username, String password) {
        loginPage.navigate();
        loginPage.login(username, password);
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message expected for: " + username + " / " + password);
    }

    @Test
    @Order(8)
    @DisplayName("TC_LOGIN_08: Forgot Password link is clickable")
    void testForgotPasswordLink() {
        assertDoesNotThrow(() -> loginPage.clickForgotPassword(),
                "Forgot Password link should be clickable");
    }

    @Test
    @Order(9)
    @DisplayName("TC_LOGIN_09: Register link redirects to registration page")
    void testRegisterLinkRedirect() {
        loginPage.clickRegisterLink();
        assertTrue(BaseDriver.driver.getCurrentUrl().contains("register"),
                "URL should contain 'register' after clicking register link");
    }
}
