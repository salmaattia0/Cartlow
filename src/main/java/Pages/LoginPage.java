package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private By profileIcon = By.xpath("//span[contains(@class,'icon-users')]");
    private By signInOption = By.linkText("Sign In");
    private By emailField = By.id("identifier");
    private By continueButton = By.xpath("//button[span[text()=' Continue ']]");
    private By passwordField = By.id("password");
    private  By signInButton = By.xpath("//button[span[text()=' Sign In ']]");
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void hoverOnProfileIcon() {
        WebElement icon = driver.findElement(profileIcon);
        Actions actions = new Actions(driver);
        actions.moveToElement(icon).perform();
    }
    public void chooseSignIn(){
        driver.findElement(signInOption).click();
    }
    public void enterEmail(String Email){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField)
        );
        emailInput.sendKeys(Email);
    }
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void enterPassword(String Password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField)
        );
        passwordInput.sendKeys(Password);
    }
    public void clickSignInButton() {
        driver.findElement(signInButton).click();
    }

}
