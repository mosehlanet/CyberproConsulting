import org.testng.annotations.Test;
import pages.BaseTest;
import pages.LoginPage;

public class TestLoginPage extends BaseTest {

    LoginPage loginPage = new LoginPage();

    @Test(description = "Login to Page Using Encapsulation")
    public void loginToApplication(){
        loginPage.loginToApplication(System.getProperty("username"),System.getProperty("password"))
                .ActionLogin();
    }
}
