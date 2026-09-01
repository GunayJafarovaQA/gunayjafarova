package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    // Butun pagelerde ucun ortaq metdolar


    protected WebDriver driver;  // her page eynı drıverı ıstıfade edır
    protected WebDriverWait wait; // explicitly wait - flaky testlerın qarsını alır


    // Constructor: page yaradılanda driver ötürülür

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Element gorunene qeder gozleyıb bıze qaytarsın

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Elementin kliklene bilir olmasını gözle ve qaytar

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

}
