package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class HomePage extends BasePage {

    private final String url = "https://abb-bank.az/";

    // "Nağd kredit" linki -> https://kredit.abb-bank.az/cash-loan (target="_blank")
    private final By cashLoanLink = By.cssSelector("a[href='https://kredit.abb-bank.az/cash-loan']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(url);
    }

    // Link yeni tab-da acilir -> yeni tab-a kecmek lazimdir
    public void goToCashLoan() {
        String originalTab = driver.getWindowHandle();
        Set<String> before = driver.getWindowHandles();

        click(cashLoanLink);

        // yeni tab acilana qeder gozle
        wait.until(d -> d.getWindowHandles().size() > before.size());

        // yeni tab handle-ni tap ve o tab-a kec
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalTab)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // yeni tab-da URL yuklenene qeder gozle
        wait.until(ExpectedConditions.urlContains("kredit.abb-bank.az/cash-loan"));
    }
}