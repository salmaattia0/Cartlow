package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By shoppingCart = By.xpath("//span[@aria-label='Shopping Cart']");
    private By viewCart = By.xpath("//a[@href='https://cartlow.com/uae/en/checkout/cart']");
    private By removeLaptop = By.xpath("//p[contains(text(), 'Dell Latitude 7490')]/ancestor::div[contains(@class,'mainItemContent')]/preceding-sibling::div[contains(@class,'main-chk')]/input[@type='checkbox']");
    private By removeButton = By.linkText("Remove All");
    private By agreeButton = By.xpath("//button[text()='Agree']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void openCart(){
        WebElement openCartElement = wait.until(ExpectedConditions.elementToBeClickable(shoppingCart));
        openCartElement.click();
    }
    public void viewCart(){
        WebElement viewCartElement = wait.until(ExpectedConditions.elementToBeClickable(viewCart));
        viewCartElement.click();
    }
    public void removeItem(){
        WebElement removeCheckBox = wait.until(ExpectedConditions.elementToBeClickable(removeLaptop));
        if(!removeCheckBox.isSelected()){
            removeCheckBox.click();
        }
    }
    public void removeAll(){
        WebElement removeAllElement = wait.until(ExpectedConditions.elementToBeClickable(removeButton));
        removeAllElement.click();
    }
    public void agree(){
        WebElement agreeElement = wait.until(ExpectedConditions.elementToBeClickable(agreeButton));
        agreeElement.click();
    }
}
