package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class LoginPage extends BaseTest{
    private By usernameLocator = By.id("user-name");
    private By passwordLocator = By.id("password");
    private By loginBtnLocator = By.id("login-button");
    private By menuBtn = By.xpath("(//button[contains(@type,'button')])[1]");
    private By pricesList = By.xpath("//div[contains(@class,'inventory_item_price')]");

    List<Double> doubletList = new ArrayList<>();

    public LoginPage loginToApplication(String user, String pass){

        driver.get("https://www.saucedemo.com/");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys(user);

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys(pass);
        return this;
    }

    public LoginPage ActionLogin(){
        driver.findElement(loginBtnLocator).click();
        return this;
    }
    public boolean loginToApp(String user, String pass){
        boolean status = false;
        driver.get("https://www.saucedemo.com/");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys(user);

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys(pass);
        driver.findElement(loginBtnLocator).click();
        if (driver.findElement(menuBtn).isDisplayed()){
            status = true;
        }else {
            status = false;
        }
        return status;
    }
    public LoginPage fetchListPrices(){

        List<WebElement> prices = driver.findElements(pricesList);

        for (WebElement element : prices){
            doubletList.add(Double.parseDouble(element.getText().substring(1)));
        }
        return this;
    }

    public LoginPage mostExpensive(){

        Double maximum = doubletList.get(0);
        for (Double price : doubletList){
            if (price > maximum){
                maximum = price;
            }
        }

        Assert.assertEquals(maximum,49.99,"Expected most expensive to equal 49.99");
        return this;
    }

}
