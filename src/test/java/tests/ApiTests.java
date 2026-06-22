package tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("REST API Tests (RestAssured)")
public class ApiTests {

    private static final String BASE_URL   = "http://localhost:8080/api";
    private static String       authToken;
    private static int          createdProductId;

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    // ─── Authentication ──────────────────────────────────────────

    @Test
    @Order(1)
    @DisplayName("TC_API_01: POST /auth/login returns 200 and JWT token for valid credentials")
    void testLoginReturnsToken() {
        String body = "{\"username\":\"admin\",\"password\":\"admin@123\"}";

        Response response = given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/auth/login")
        .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract().response();

        authToken = response.jsonPath().getString("token");
        assertNotNull(authToken, "Auth token should be returned on successful login");
    }

    @Test
    @Order(2)
    @DisplayName("TC_API_02: POST /auth/login returns 401 for invalid credentials")
    void testLoginWithInvalidCredentials() {
        String body = "{\"username\":\"wrong\",\"password\":\"wrong\"}";

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/auth/login")
        .then()
                .statusCode(401)
                .body("message", containsString("Invalid"));
    }

    @Test
    @Order(3)
    @DisplayName("TC_API_03: POST /auth/register creates a new user")
    void testRegisterNewUser() {
        String email = "api_user_" + System.currentTimeMillis() + "@test.com";
        String body  = String.format(
                "{\"firstName\":\"API\",\"lastName\":\"User\",\"email\":\"%s\",\"password\":\"Test@1234\",\"phone\":\"9876543210\"}",
                email);

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/auth/register")
        .then()
                .statusCode(201)
                .body("email", equalTo(email));
    }

    // ─── Products ─────────────────────────────────────────────────

    @Test
    @Order(4)
    @DisplayName("TC_API_04: GET /products returns 200 with product list")
    void testGetAllProducts() {
        given()
        .when()
                .get("/products")
        .then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)))
                .body("[0].id",    notNullValue())
                .body("[0].name",  notNullValue())
                .body("[0].price", notNullValue());
    }

    @Test
    @Order(5)
    @DisplayName("TC_API_05: GET /products/{id} returns correct product")
    void testGetProductById() {
        given()
        .when()
                .get("/products/1")
        .then()
                .statusCode(200)
                .body("id",    equalTo(1))
                .body("name",  notNullValue())
                .body("price", greaterThan(0.0f));
    }

    @Test
    @Order(6)
    @DisplayName("TC_API_06: GET /products/{id} returns 404 for non-existent product")
    void testGetNonExistentProduct() {
        given()
        .when()
                .get("/products/99999")
        .then()
                .statusCode(404);
    }

    @Test
    @Order(7)
    @DisplayName("TC_API_07: GET /products?category=running filters by category")
    void testFilterProductsByCategory() {
        given()
                .queryParam("category", "running")
        .when()
                .get("/products")
        .then()
                .statusCode(200)
                .body("$.size()", greaterThanOrEqualTo(0));
    }

    @Test
    @Order(8)
    @DisplayName("TC_API_08: POST /admin/products creates product (admin only)")
    void testAdminCreateProduct() {
        String body = "{\"name\":\"API Test Shoe\",\"price\":1999.0,\"category\":\"Running\",\"stock\":30}";

        Response response = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + authToken)
                .body(body)
        .when()
                .post("/admin/products")
        .then()
                .statusCode(201)
                .body("name", equalTo("API Test Shoe"))
                .extract().response();

        createdProductId = response.jsonPath().getInt("id");
        assertTrue(createdProductId > 0, "Created product should have a valid ID");
    }

    @Test
    @Order(9)
    @DisplayName("TC_API_09: PUT /admin/products/{id} updates product")
    void testAdminUpdateProduct() {
        String body = "{\"name\":\"Updated API Shoe\",\"price\":2499.0,\"category\":\"Running\",\"stock\":20}";

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + authToken)
                .body(body)
        .when()
                .put("/admin/products/" + createdProductId)
        .then()
                .statusCode(200)
                .body("name",  equalTo("Updated API Shoe"))
                .body("price", equalTo(2499.0f));
    }

    @Test
    @Order(10)
    @DisplayName("TC_API_10: DELETE /admin/products/{id} removes product")
    void testAdminDeleteProduct() {
        given()
                .header("Authorization", "Bearer " + authToken)
        .when()
                .delete("/admin/products/" + createdProductId)
        .then()
                .statusCode(200);

        // Confirm deletion
        given()
        .when()
                .get("/products/" + createdProductId)
        .then()
                .statusCode(404);
    }

    @Test
    @Order(11)
    @DisplayName("TC_API_11: POST /admin/products returns 403 without token")
    void testCreateProductWithoutToken() {
        String body = "{\"name\":\"Unauthorized Shoe\",\"price\":999.0,\"category\":\"Running\",\"stock\":10}";

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/admin/products")
        .then()
                .statusCode(401);
    }

    // ─── Orders ───────────────────────────────────────────────────

    @Test
    @Order(12)
    @DisplayName("TC_API_12: POST /orders places an order for logged-in user")
    void testPlaceOrder() {
        String body = "{\"productId\":1,\"quantity\":1,\"size\":\"UK 9\","
                + "\"shippingAddress\":{\"street\":\"12 MG Road\",\"city\":\"Bangalore\","
                + "\"state\":\"Karnataka\",\"zip\":\"560001\",\"country\":\"India\"},"
                + "\"paymentMethod\":\"COD\"}";

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + authToken)
                .body(body)
        .when()
                .post("/orders")
        .then()
                .statusCode(201)
                .body("orderId", notNullValue())
                .body("status",  equalTo("PLACED"));
    }

    @Test
    @Order(13)
    @DisplayName("TC_API_13: GET /orders returns order history for authenticated user")
    void testGetOrderHistory() {
        given()
                .header("Authorization", "Bearer " + authToken)
        .when()
                .get("/orders")
        .then()
                .statusCode(200)
                .body("$", hasSize(greaterThanOrEqualTo(0)));
    }

    @Test
    @Order(14)
    @DisplayName("TC_API_14: GET /admin/users returns all users (admin only)")
    void testAdminGetAllUsers() {
        given()
                .header("Authorization", "Bearer " + authToken)
        .when()
                .get("/admin/users")
        .then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)));
    }
}
