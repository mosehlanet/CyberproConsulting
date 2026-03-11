import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class DataChallenge {

    @Test
    public void verifyDatabaseConsistency(){
        // Mock DB Result Set
        List<String> dbUsers = List.of("Admin", "Standard", "Problem", "Performance");

        // INTERVIEW TASK:
        // 1. Iterate through the list.
        for (String user : dbUsers){
            System.out.println(user);
        }
        // 2. Check if "Admin" exists in the list.
        boolean hasAdmin = dbUsers.contains("Admin");
        System.out.println("Admin exists in the list ? "+hasAdmin);

        // 3. If "Problem" is found, print "Error: Known data issue".
        dbUsers.stream()
                .filter(user -> dbUsers.contains("Problem"))
                .findFirst()
                .ifPresent(System.out::println);

        // 4. Verify the total count of users is 4.
        Assert.assertEquals(dbUsers.size(),4,"Expected the List size to be 4");
    }
}
