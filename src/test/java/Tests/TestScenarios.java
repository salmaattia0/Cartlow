package Tests;

import Pages.CartPage;
import Pages.CheckOutPage;
import Pages.HomePage;
import Pages.LoginPage;
import org.testng.annotations.Test;
import utils.PropertiesReader;

public class TestScenarios extends BaseTest{
    @Test
    public void AutomationTask() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.hoverOnProfileIcon();
        loginPage.chooseSignIn();
        loginPage.enterEmail(PropertiesReader.getProperty("email"));
        loginPage.clickContinue();
        loginPage.enterPassword(PropertiesReader.getProperty("password"));
        loginPage.clickSignInButton();

        HomePage homePage = new HomePage(driver);
        homePage.clickOnLaptopTab();
        homePage.selectLaptop();
        homePage.addLaptopToCart();

        homePage.clickOnSmartWatchTab();
        homePage.selectSmartWatch();
        homePage.increaseItems();
        homePage.addSmartWatchToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        cartPage.viewCart();
        cartPage.removeItem();
        cartPage.removeAll();
        cartPage.agree();

        CheckOutPage checkOutPage = new CheckOutPage(driver);
        checkOutPage.checkOut();
        checkOutPage.SelectOneState("Abu Dhabi");
        checkOutPage.SelectOneCity("Abu Al Abyad");
        checkOutPage.enterAddress("Cairo, Egypt");
        checkOutPage.clickSave();
        checkOutPage.isPhoneErrorDisplayed();
    }
}
