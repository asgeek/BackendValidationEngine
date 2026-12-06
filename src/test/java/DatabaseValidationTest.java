import models.User;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DatabaseValidationTest {

    @Test
    public void testEnvironmentSetup() {
        System.out.println("JUnit is working!");
    }

    @Test
    public void validateUserStatusUpdate() {
        List<User> users = DataLoader.loadUsers("test-data.csv");
        User firstUser = users.get(0);

        int id = firstUser.getId();
        String expectedStatus = firstUser.getExpectedStatus();

        String actualStatus = DatabaseManager.getUserStatus(id);

        assertEquals(expectedStatus, actualStatus, "User status did not match database state!");
    }
}
