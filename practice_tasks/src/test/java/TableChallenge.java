import org.testng.annotations.Test;
import pages.BaseTest;
import pages.LoginPage;

public class TableChallenge extends BaseTest {
    LoginPage loginPage = new LoginPage();

    @Test
    public void validatePriceInTable(){
        // (Pre-requisite: Candidate must login first)
        // INTERVIEW TASK:
        // 1. Locate all the product prices on the inventory page.
        // 2. Convert the price strings (e.g., "$29.99") into actual numeric Double values.
        // 3. Find the most expensive item in the list.
        // 4. Assert that the most expensive item is equal to 49.99.

        loginPage.loginToApplication(System.getProperty("username"),System.getProperty("password"))
                .ActionLogin().fetchListPrices().mostExpensive();

    }
}
