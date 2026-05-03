package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {
    public static WebDriver driver;

    public static WebDriver setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;
    }
}

