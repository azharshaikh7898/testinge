# SauceDemo Selenium Automation (Java + TestNG)

This project automates the SauceDemo purchase flow using:
- Selenium WebDriver
- TestNG
- Page Object Model (POM)
- Explicit waits (`WebDriverWait`)

## Project Structure

```text
src/
  pages/
    LoginPage.java
    ProductsPage.java
    CartPage.java
    CheckoutPage.java
  tests/
    PurchaseTest.java
  utils/
    BaseTest.java
```

## Prerequisites

Install the following on Linux/Ubuntu:

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk maven google-chrome-stable
```

Verify installation:

```bash
java -version
mvn -version
google-chrome --version
```

## How To Run Tests

From project root (`/home/azhar/SAUCE`):

```bash
mvn test
```

Run quietly:

```bash
mvn test -q
```

## Runtime Options

`BaseTest` supports optional JVM properties:

1. Run in headed mode (browser visible):

```bash
mvn test -Dheadless=false
```

2. Use a specific browser binary:

```bash
mvn test -Dchrome.binary=/path/to/chrome-or-chromium
```

Examples:

```bash
mvn test -Dchrome.binary=/usr/bin/google-chrome
mvn test -Dchrome.binary=/snap/bin/chromium
```

## Common Issue Fixes

### 1) `SessionNotCreatedException` / ChromeDriver mismatch

If you see warnings about `/usr/bin/chromedriver` not matching Chrome version, remove old system chromedriver so WebDriverManager can use a compatible one:

```bash
sudo apt remove -y chromium-chromedriver chromedriver || true
sudo rm -f /usr/bin/chromedriver
mvn test
```

### 2) Chrome binary not found

Check available binaries:

```bash
command -v google-chrome
command -v google-chrome-stable
command -v chromium
command -v chromium-browser
```

Then pass one explicitly:

```bash
mvn test -Dchrome.binary=/usr/bin/google-chrome
```

## Test Report

After execution, check:

- `target/surefire-reports/`
