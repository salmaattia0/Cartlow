# Cartlow Test Automation Task

## Website Under Test: [Cartlow UAE](https://cartlow.com/uae/en)

---

## Test Case Modules
- Login  
- Homepage  
- Change Country  
- Change Language  
- Search  
- Cart  
- Account  
- Checkout  

---

## Automation Approach
- **Tool:** Selenium WebDriver  
- **Design Pattern:** Page Object Model (POM)  
- **Language:** Java
- **Browser:** Firefox  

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

## Project Setup
1. Make sure **Java 18+** and **Maven** are installed.  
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
## Project Structure
Cartlow
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── Pages
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckOutPage.java
│   │   │   │   ├── HomePage.java
│   │   │   │   └── LoginPage.java
│   │   │   └── utils
│   │   │       └── PropertiesReader.java
│   │   └── resources
│   │       └── Data.properties
│   └── test
│       └── java
│           └── Tests
│               ├── BaseTest.java
│               └── TestScenarios.java
├── target
├── .gitignore
└── pom.xml

