package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CashLoanPage extends BasePage {

    private final String url = "https://kredit.abb-bank.az/cash-loan";

    // Locators — Chakra UI slider-leri div[role="slider"] elementleridir
    // 3 slider: 0=meblg, 1=muddet, 2=faiz derecesi
    private final By sliderThumbs = By.cssSelector("div[role='slider']");

    // "Aylıq kredit ödənişi" label-inden sonraki AZN meblegi
    private final By monthlyPayment = By.xpath(
        "//p[normalize-space()='Aylıq kredit ödənişi']/following::p[contains(., 'AZN')][1]"
    );

    public CashLoanPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(url);
    }

    public void setAmount(int azn) {
        setSliderValue(0, azn);
    }

    public void setPeriod(int months) {
        setSliderValue(1, months);
    }

    // Faiz derecesi step-i 0.1-dir
    public void setInterestRate(double percent) {
        setSliderValue(2, percent);
    }

    public String getMonthlyPayment() {
        // Aylıq odenis elementi ekranın üst tərəfindədir — ora scroll edek
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(monthlyPayment));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        return el.getText().trim();
    }

    // Slider-i ARROW deyerlerle targete catdıriq
    private void setSliderValue(int index, double target) {
        // Chakra slider-leri yuklenene qeder gozle (SPA render lazımdır)
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(sliderThumbs, 2));
        List<WebElement> thumbs = driver.findElements(sliderThumbs);
        WebElement slider = thumbs.get(index);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Slider-i ekranın ortasına scroll et + focus ver (click yerine JS focus daha etibarlıdır)
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", slider);
        js.executeScript("arguments[0].focus();", slider);

        Actions actions = new Actions(driver);
        double currentValue = getSliderValue(slider);

        // hedefe catana kimi saga ve ya sola oxa baxiriq
        while (currentValue != target) {
            if (currentValue < target) {
                actions.sendKeys(Keys.ARROW_RIGHT).perform();
            } else {
                actions.sendKeys(Keys.ARROW_LEFT).perform();
            }
            double next = getSliderValue(slider);
            if (next == currentValue) break; // min/max-da ilisib qalmışdır
            currentValue = next;
        }
    }

    // Sliderın hazırki valuesun bize versin
    private double getSliderValue(WebElement slider) {
        return Double.parseDouble(slider.getAttribute("aria-valuenow"));
    }
}
