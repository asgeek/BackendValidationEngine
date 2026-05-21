import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StatusValidatorTest {

    @Test
    public void allowsPendingToActive() {
        StatusValidator validator = new StatusValidator();          // arrange
        boolean result = validator.isValidTransition("PENDING", "ACTIVE"); // act
        assertTrue(result);                                          // assert
    }

    @Test
    public void rejectsActiveToPending() {
        StatusValidator validator = new StatusValidator();
        boolean result = validator.isValidTransition("ACTIVE", "PENDING");
        assertFalse(result);
    }

    @Test
    public void handlesNullSafely() {
        StatusValidator validator = new StatusValidator();
        assertFalse(validator.isValidTransition(null, "ACTIVE"));
    }
}
