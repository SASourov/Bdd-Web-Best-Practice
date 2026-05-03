package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    public WebDriverWait wait;

    public WebDriver driver;

    public WaitUtils(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver , Duration.ofSeconds(20));
    }

    public void clearWhenVisible(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
    }

    public void clickWhenVisible(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element)).click();
    }
}
