import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebChallenge {
    WebDriver driver;
    private By usernameLocator = By.id("user-name");
    private By passwordLocator = By.id("password");
    private By loginBtnLocator = By.id("login-button");
    private By menuBtn = By.xpath("(//button[contains(@type,'button')])[1]");

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    public void executeLoginWorkflow() {
        driver.get("https://www.saucedemo.com/");

        // INTERVIEW TASK:
        // 1. Locate Username, Password, and Login Button
        // 2. Perform Login with "standard_user" and "secret_sauce"
        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("standard_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");

        driver.findElement(loginBtnLocator).click();
        // 3. Assert that login was successful

        driver.findElement(menuBtn).isDisplayed();

        Assert.assertTrue(driver.findElement(menuBtn).isDisplayed(),"login was successful");


    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
