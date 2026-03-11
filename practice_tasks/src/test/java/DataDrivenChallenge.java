import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BaseTest;
import pages.LoginPage;

import java.util.Base64;

public class DataDrivenChallenge extends BaseTest {

    LoginPage loginPage = new LoginPage();

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testMultipleUsers(String username, String password) {
        // INTERVIEW TASK:
        // 1. Use the provided 'username' and 'password' from the DataProvider.
        // 2. Navigate to SauceDemo and attempt login.
        // 3. Print the result for each user (e.g., if they logged in or got an error).
        boolean loginStatus = loginPage.loginToApp(username,password);

        if (loginStatus){
            System.out.println("Login was success for " + username);
        }else {
            System.out.printf("user "+username+" failed to login");
        }


    }
}
