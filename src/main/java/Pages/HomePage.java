package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By laptopTab = By.xpath("//a[@href='/laptops' and @title='Laptops']");
    private By smartWatchTab = By.xpath("//a[@href='/smartwatches' and @title='Smartwatches']");

    private By loadMoreButton = By.xpath("//button[contains(., 'Load More')]");
    private By targetLaptop = By.xpath("//span[contains(text(), 'Dell Latitude 7490 Intel Core i7-8650U')]");
    private By targetSmartWatch = By.xpath("//span[contains(text(), 'Apple Watch Series 6 (GPS + Cellular, 44mm) - Silver Aluminium Case with White Sport Band')]");

    private By addToCartButton = By.xpath("//button[contains(., 'Add To Cart')]");
    private By addMoreItems = By.xpath("//span[@aria-label='Increase Quantity']");
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickOnLaptopTab() {
        WebElement laptopsElement = wait.until(ExpectedConditions.elementToBeClickable(laptopTab));
        laptopsElement.click();
    }

    public void clickOnSmartWatchTab() {
        WebElement smartWatchesElement = wait.until(ExpectedConditions.elementToBeClickable(smartWatchTab));
        smartWatchesElement.click();
    }

    private void scrollDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000);");
    }

    public void selectLaptop() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        boolean found = false;

        while (!found) {
            try {
                WebElement laptop = wait.until(ExpectedConditions.presenceOfElementLocated(targetLaptop));
                js.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", laptop);
                wait.until(ExpectedConditions.visibilityOf(laptop));
                js.executeScript("arguments[0].click();", laptop);
                found = true;
            } catch (TimeoutException | NoSuchElementException e) {
                try {
                    WebElement loadMore = driver.findElement(loadMoreButton);
                    js.executeScript("arguments[0].scrollIntoView({block:'center'});", loadMore);
                    js.executeScript("arguments[0].click();", loadMore);
                    Thread.sleep(300);
                } catch (NoSuchElementException ignored) {
                    scrollDown();
                } catch (InterruptedException ignored) {}
            }
        }
    }

    public void selectSmartWatch() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        boolean found = false;

        while (!found) {
            try {
                WebElement smartwatch = wait.until(ExpectedConditions.presenceOfElementLocated(targetSmartWatch));
                js.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", smartwatch);
                wait.until(ExpectedConditions.visibilityOf(smartwatch));
                js.executeScript("arguments[0].click();", smartwatch);
                found = true;
            } catch (TimeoutException | NoSuchElementException e) {
                try {
                    WebElement loadMore = driver.findElement(loadMoreButton);
                    js.executeScript("arguments[0].scrollIntoView({block:'center'});", loadMore);
                    js.executeScript("arguments[0].click();", loadMore);
                    Thread.sleep(300);
                } catch (NoSuchElementException ignored) {
                    scrollDown();
                } catch (InterruptedException ignored) {}
            }
        }
    }

    public void addLaptopToCart() {
        WebElement addCart = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addCart);
    }
    public void addSmartWatchToCart() {
        WebElement addCart = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addCart);
    }
    public void increaseItems (){
        WebElement addItems = wait.until(ExpectedConditions.elementToBeClickable(addMoreItems));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addItems);
    }
}
