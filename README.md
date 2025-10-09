# Cartlow Test Automation Task

## Website Under Test: [Cartlow UAE](https://cartlow.com/uae/en)

## Automation Approach
- **Tool:** Selenium WebDriver  
- **Design Pattern:** Page Object Model (POM)  
- **Language:** Java
- **Browser:** Firefox

---

## Project Setup
1. Make sure **Java 18+** are installed.  
2. Clone the repository:  
```
git clone https://github.com/salmaattia0/Cartlow.git
```
3. Navigate to the project directory and install dependencies:  
```
mvn install
```
---

## Running Tests
To execute all test scenarios:
```
mvn test
```
---

## Project Structure 
**Cartlow/**
- **.idea/** → IntelliJ IDEA project configuration files  
- **.mvn/** → Maven wrapper files  
- **src/**
  - **main/**
    - **java/**
      - **Pages/** → Page Object Model (POM) classes representing different web pages  
      - **utils/** → Utility classes for reading files (e.g., test data, configurations)  
    - **resources/** → Test data files (Properties) used for Data-Driven Testing (DDT)  
  - **test/**
    - **java/**
      - **Tests/** → Test class containing the complete end-to-end scenario (Login → Browse → Cart → Checkout)
- **target/** → Maven build output directory  
- **.gitignore** → Git ignore rules  
- **pom.xml** → Maven project configuration file (dependencies, build setup)

---

## Test Scenario Steps
1. Login with the created account.  
2. Open the homepage.  
3. Click on the **Laptops** tab.  
4. Select the item:  
   - Dell Latitude 7490 Intel Core i7-8650U 14" FHD Display, 16GB RAM, 512GB SSD, Windows 10 Pro  
5. Add **1 item** to the cart.  
6. Go to the **Smartwatches** tab.  
7. Select the item:  
   - Apple Watch Series 6 (40mm, GPS + Cellular) Gold Aluminum Case with Pink Sand Sport Band  
   - Connectivity: GPS and Cellular  
   - Color: Silver  
   - Size: 44mm  
8. Add **2 items** to the cart.  
9. Open the cart → **View cart**.  
10. Remove the laptop.  
11. Proceed to checkout.  

---

## Test Data Management
This project follows a **data-driven testing (DDT)** approach, separating test logic from test data for better scalability and maintainability.
- **`Data.properties`** – stores configuration and environment details such as:
  - Base URL
  - Valid user credentials

---

## Test Base
The **BaseTest.java** class is responsible for setting up and tearing down the WebDriver before and after each test case.  

### Key Responsibilities:
- Initializes the **Firefox WebDriver**.
- Maximizes the browser window and navigates to the ParaBank URL.
- Ensures that the browser is closed after each test to avoid resource leaks.

---

## Test Scenario Steps
1. Login with the created account.  
2. Open the homepage.  
3. Click on the **Laptops** tab.  
4. Select the item:  
   - Dell Latitude 7490 Intel Core i7-8650U 14" FHD Display, 16GB RAM, 512GB SSD, Windows 10 Pro  
5. Add **1 item** to the cart.  
6. Go to the **Smartwatches** tab.  
7. Select the item:  
   - Apple Watch Series 6 (40mm, GPS + Cellular) Gold Aluminum Case with Pink Sand Sport Band  
   - Connectivity: GPS and Cellular  
   - Color: Silver  
   - Size: 44mm  
8. Add **2 items** to the cart.  
9. Open the cart → **View cart**.  
10. Remove the laptop.  
11. Proceed to checkout.  

---
