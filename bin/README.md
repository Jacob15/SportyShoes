# Sporty Shoes – Comprehensive QA & Testing Suite

A full-stack QA automation framework for the **Sporty Shoes** e-commerce web application,
combining UI automation, API testing, and performance testing across four tools.

---

## Project Structure

```
SportyShoesQA/
├── pom.xml                                   Maven build & dependency config
├── src/
│   ├── main/java/pages/                      Page Object Model (POM) classes
│   │   ├── BaseDriver.java                   WebDriver setup & teardown
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── RegisterPage.java
│   │   ├── ProductPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── test/
│       ├── java/tests/                       JUnit 5 test classes
│       │   ├── HomePageTests.java            TC_HOME_01 – TC_HOME_08
│       │   ├── LoginTests.java               TC_LOGIN_01 – TC_LOGIN_09
│       │   ├── RegistrationTests.java        TC_REG_01  – TC_REG_07
│       │   ├── ProductTests.java             TC_PROD_01 – TC_PROD_11
│       │   ├── CartTests.java                TC_CART_01 – TC_CART_08
│       │   ├── CheckoutTests.java            TC_CHK_01  – TC_CHK_06
│       │   ├── AdminTests.java               TC_ADMIN_01– TC_ADMIN_08
│       │   └── ApiTests.java                 TC_API_01  – TC_API_14 (RestAssured)
│       └── resources/
│           └── log4j2.xml                    Logging config
├── jmeter/
│   └── sporty_shoes_performance_test.jmx     JMeter performance test plan
└── postman/
    ├── SportyShoes_API_Collection.postman_collection.json
    └── SportyShoes_Local.postman_environment.json
```

---

## Prerequisites

| Tool              | Version     | Download                                    |
|-------------------|-------------|---------------------------------------------|
| Java JDK          | 11+         | https://adoptium.net                        |
| Maven             | 3.8+        | https://maven.apache.org                    |
| Google Chrome     | Latest      | https://www.google.com/chrome               |
| Apache JMeter     | 5.6.1       | https://jmeter.apache.org                   |
| Postman           | Latest      | https://www.postman.com/downloads           |
| Sporty Shoes App  | Running     | Start app on http://localhost:8080          |

---

## 1 · Selenium + JUnit 5 Tests

### What is tested

| Test Class            | Area                       | Cases |
|-----------------------|----------------------------|-------|
| HomePageTests         | Home page UI               | 8     |
| LoginTests            | Login validation           | 9     |
| RegistrationTests     | User registration          | 7     |
| ProductTests          | Product list & detail      | 11    |
| CartTests             | Shopping cart              | 8     |
| CheckoutTests         | Checkout & order placement | 6     |
| AdminTests            | Admin CRUD & access control| 8     |
| ApiTests (RestAssured)| REST API integration       | 14    |

### Run all tests
```bash
cd SportyShoesQA
mvn clean test
```

### Run a single test class
```bash
mvn clean test -Dtest=LoginTests
```

### Run tests by tag (e.g. smoke)
```bash
mvn clean test -Dgroups=smoke
```

Reports are generated at `target/surefire-reports/`.

---

## 2 · Apache JMeter – Performance Tests

### File
`jmeter/sporty_shoes_performance_test.jmx`

### Thread Groups

| Thread Group                        | Users | Ramp-Up | Loops | Purpose          |
|-------------------------------------|-------|---------|-------|------------------|
| TG1 – Login Load Test               | 50    | 30 s    | 3     | Login throughput |
| TG2 – Browse & Checkout Stress      | 100   | 60 s    | 1     | End-to-end stress|

### Test Cases in the Plan

| ID          | Request                        | Assertion              |
|-------------|--------------------------------|------------------------|
| TC-PERF-01  | POST /api/auth/login           | Status 200, < 2000 ms  |
| TC-PERF-02  | GET  /api/products             | Status 200, < 2000 ms  |
| TC-PERF-03  | GET  /api/products/1           | Status 200, < 1500 ms  |
| TC-PERF-04  | GET  /                         | Status 200, < 3000 ms  |
| TC-PERF-05  | GET  /category/running         | Status 200             |
| TC-PERF-06  | GET  /api/products?search=Nike | Status 200, < 2500 ms  |
| TC-PERF-07  | POST /api/orders               | Status 201, < 3000 ms  |

### Run via CLI (non-GUI mode)
```bash
jmeter -n \
  -t jmeter/sporty_shoes_performance_test.jmx \
  -l results/results.jtl \
  -e -o results/html-report
```
Open `results/html-report/index.html` to view the dashboard.

---

## 3 · Postman – API Tests

### Files
- Collection: `postman/SportyShoes_API_Collection.postman_collection.json`
- Environment: `postman/SportyShoes_Local.postman_environment.json`

### Import into Postman
1. Open Postman → **Import** → drag both JSON files.
2. Select **Sporty Shoes – Local Environment** in the top-right dropdown.
3. Open the collection and click **Run collection** (Collection Runner).

### Test Cases in the Collection

| ID         | Method | Endpoint                  | Validates                         |
|------------|--------|---------------------------|-----------------------------------|
| TC_API_01  | POST   | /auth/login               | 200, token returned               |
| TC_API_02  | POST   | /auth/login               | 401 for wrong credentials         |
| TC_API_03  | POST   | /auth/register            | 201, email matches                |
| TC_API_04  | POST   | /auth/register            | 409 for duplicate email           |
| TC_API_05  | GET    | /products                 | 200, array with id/name/price     |
| TC_API_06  | GET    | /products/{id}            | 200, correct product              |
| TC_API_07  | GET    | /products/99999           | 404                               |
| TC_API_08  | GET    | /products?category=running| 200, all items match category     |
| TC_API_09  | POST   | /admin/products           | 201, ID generated (admin auth)    |
| TC_API_10  | PUT    | /admin/products/{id}      | 200, updated fields               |
| TC_API_11  | DELETE | /admin/products/{id}      | 200, deletion confirmed           |
| TC_API_12  | POST   | /admin/products           | 401 without token                 |
| TC_API_13  | POST   | /orders                   | 201, status = PLACED              |
| TC_API_14  | GET    | /orders                   | 200, order history array          |
| TC_API_15  | GET    | /orders/{id}              | 200, matching order               |
| TC_API_16  | POST   | /orders                   | 401 without auth                  |
| TC_API_17  | GET    | /admin/users              | 200, user list (admin)            |
| TC_API_18  | GET    | /admin/users              | 403 for non-admin                 |

### Run via Newman (CLI)
```bash
npm install -g newman
newman run postman/SportyShoes_API_Collection.postman_collection.json \
  -e postman/SportyShoes_Local.postman_environment.json \
  --reporters cli,htmlextra \
  --reporter-htmlextra-export results/postman-report.html
```

---

## Test ID Summary

| Range           | Area                  |
|-----------------|-----------------------|
| TC_HOME_01–08   | Home Page UI          |
| TC_LOGIN_01–09  | Login                 |
| TC_REG_01–07    | Registration          |
| TC_PROD_01–11   | Products              |
| TC_CART_01–08   | Shopping Cart         |
| TC_CHK_01–06    | Checkout              |
| TC_ADMIN_01–08  | Admin Panel           |
| TC_API_01–18    | REST API              |
| TC-PERF-01–07   | Performance (JMeter)  |
| **Total**       | **82 test cases**     |
