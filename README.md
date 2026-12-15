# Selenium & RestAssured Test Automation Framework

A beginner-friendly test automation project built with **Java 21**, covering both **UI automation** and **API automation**.

## Tech Stack

| Tool | Purpose |
|---|---|
| Java 21 | Programming language |
| Maven | Build and dependency management |
| Selenium WebDriver 4.27.0 | Browser (UI) automation |
| TestNG 7.10.2 | Test framework |
| RestAssured 5.5.0 | API automation |
| Google Chrome | Test browser |
| IntelliJ IDEA | IDE |

## What is covered

### UI Automation: [SauceDemo](https://www.saucedemo.com)
- Valid login (URL and page title check)
- Locked-out user and wrong-password error messages
- Adding two products to the cart and checking the cart badge
- Verifying product names and prices in the cart
- Checkout: item total + tax = total, and order confirmation
- Checkout with an empty first name (validation error)
- Data-driven login tests using a TestNG DataProvider
- Automatic screenshot on test failure (TestNG listener)

### API Automation: [Restful-Booker](https://restful-booker.herokuapp.com)
- Full request chain: get token, create, read, update, delete booking
- Booking id and token are extracted and reused between requests
- Negative tests: update without token (403), non-existent booking (404), fetching a deleted booking (404)

### Locators
- CSS selector and XPath examples for a sign-up form

## Framework Design

- **Page Object Model (POM):** each page has its own class (`LoginPage`, `InventoryPage`, `CartPage`, `CheckoutPage`)
- **Explicit waits only:** no `Thread.sleep`
- **BaseTest:** common browser setup and teardown
- **Data-driven testing:** login data supplied by `LoginDataProvider`
- **Failure screenshots:** saved in the `screenshots` folder

## Project Structure

```
src/test/java/com/frugaltesting
├── api        -> BookingApiTest
├── base       -> BaseTest
├── locators   -> SignupLocatorTest
├── pages      -> LoginPage, InventoryPage, CartPage, CheckoutPage
├── tests      -> LoginTest, LoginNegativeTest, CartCheckoutTest, ScreenshotListener
└── utils      -> LoginDataProvider
```

## How to Run

**Prerequisites:** JDK 21, Maven, Google Chrome, internet connection.

```bash
git clone https://github.com/aveena10/selenium-restassured-automation.git
cd selenium-restassured-automation
mvn test
```

Or open the project in IntelliJ IDEA and right-click a test class or package, then choose **Run**.

## Results

- UI tests: 7 / 7 passed
- API tests: 8 / 8 passed

## Author

**Aveena**: learning software testing and automation.
