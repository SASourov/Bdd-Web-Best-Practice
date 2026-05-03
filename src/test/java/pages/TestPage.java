package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class TestPage {
    public WebDriver driver;
    public WaitUtils wait;

    public TestPage(WebDriver driver){
        PageFactory.initElements(driver, this);

        wait = new WaitUtils(driver);
    }
    @FindBy(xpath = "//a[@href='/products']")
    public WebElement productMenu;

    public void clickProductMenu(){
        wait.clickWhenVisible(productMenu);
    }
}
