package steps;

import base.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.TestPage;

public class TestSteps {
    public WebDriver driver;

    TestPage tp;

    public TestSteps(){
        this.driver = Hooks.setUp();
        tp = new TestPage(driver);
    }

    @Given("user land our website")
    public void user_land_our_website() {
        driver.get("https://automationexercise.com/");
    }
    @When("user click on product btn")
    public void user_click_on_product_btn() {
        tp.clickProductMenu();
    }
}
