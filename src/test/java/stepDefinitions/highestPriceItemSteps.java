package stepDefinitions;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.*;

public class highestPriceItemSteps {
    WebDriver driver;
    String highestPriceItemName = "";

    @Given("I am on the SauceDemo login page")
    public void i_am_on_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("I enter username {string}")
    public void i_enter_username(String username) {
        driver.findElement(By.id("user-name")).sendKeys(username);
    }

    @When("I enter password {string}")
    public void i_enter_password(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("I click on the login button")
    public void i_click_on_login_button() {
        driver.findElement(By.id("login-button")).click();
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        //alert.dismiss();
    }

    @When("I add the highest price item to the cart")
    public void i_add_highest_price_item() {
        List<WebElement> items = driver.findElements(By.className("inventory_item_price"));
        double maxPrice = 0.0;
        WebElement addButtonOfHighestItem = null;
        int count=1;

        for (WebElement item : items) {
            String priceText = item.getText();
            double price = Double.parseDouble(priceText.replace("$", ""));

            if (price > maxPrice) {
                maxPrice = price;
                highestPriceItemName = driver.findElement(By.xpath("(//div[@data-test='inventory-item-name'])["+count+"]")).getText();
                addButtonOfHighestItem = driver.findElement(By.xpath("(//button[contains(text(),'Add to cart')])"+"["+count+"]"));
            }
            count++;
        }
        System.out.println(highestPriceItemName);

        if (addButtonOfHighestItem != null) {
            addButtonOfHighestItem.click();

            By cartBadge = By.xpath("//span[@data-test='shopping-cart-badge']");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Boolean badge = wait.until(ExpectedConditions.textToBePresentInElementLocated(cartBadge, "1"));
        }
    }

    @When("I go to the cart page")
    public void i_go_to_cart() {

        driver.findElement(By.className("shopping_cart_link")).click();
    }

    @Then("the highest price item should be present in the cart")
    public void highest_price_item_should_be_present() {
        String cartItemName = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(highestPriceItemName, cartItemName);
        driver.quit();
    }
}
