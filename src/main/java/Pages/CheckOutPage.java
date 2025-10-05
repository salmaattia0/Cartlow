package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckOutPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By checkOutButton = By.xpath("//a[contains(@class,'primary-button') and contains(text(),'Checkout')]");
    private By selectStateDropdown = By.xpath("//select[@name='billing._state']");
    private By selectCityDropdown = By.xpath("//select[@name='billing.city']");
    private By writeAddress = By.xpath("//input[@placeholder='Address']");
    private By saveButton = By.xpath("//button[text()='Save']");
    private By phoneErrorMsg = By.xpath("//input[@id='billing.phone']");

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void checkOut(){
        try {
            WebElement agreeButton = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Agree']")));
            agreeButton.click();
        } catch (Exception e) {
        }
        WebElement checkOutElem = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkOutButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkOutElem);

        checkOutElem.click();
    }
    // Proceeding to checkout needs OTP verification
    public void SelectOneState(String state){
        WebElement stateDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(selectStateDropdown));
        wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(stateDropdown, By.xpath(".//option[text()='" + state + "']")));
        Select select = new Select(stateDropdown);
        select.selectByVisibleText(state);
    }
    public void SelectOneCity(String city){
        WebElement cityDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(selectCityDropdown));
        wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(cityDropdown, By.xpath(".//option[text()='" + city + "']")));
        Select select = new Select(cityDropdown);
        select.selectByVisibleText(city);
    }
    public void enterAddress (String address){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addressInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(writeAddress)
        );
        addressInput.sendKeys(address);
    }
    public void clickSave() {
        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveBtn.click();
    }
    public boolean isPhoneErrorDisplayed() {
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneErrorMsg));
            return errorElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
