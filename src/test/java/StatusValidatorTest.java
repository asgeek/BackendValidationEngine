import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StatusValidatorTest {

    @Test
    @DisplayName("allows PENDING -> ACTIVE")
    public void allowsPendingToActive() {
        StatusValidator validator = new StatusValidator();                  // arrange
        boolean result = validator.isValidTransition("PENDING", "ACTIVE");  // act
        assertTrue(result);                                                 // assert
    }

    @Test
    @DisplayName("rejects the reverse: ACTIVE -> PENDING")
    public void rejectsActiveToPending() {
        StatusValidator validator = new StatusValidator();                  // arrange
        boolean result = validator.isValidTransition("ACTIVE", "PENDING");  // act
        assertFalse(result);                                                // assert
    }

    @Test
    @DisplayName("rejects unknown statuses")
    public void rejectsUnknownStatus() {
        StatusValidator validator = new StatusValidator();               // arrange
        boolean result = validator.isValidTransition("FOO", "BAR");      // act
        assertFalse(result);                                             // assert
    }

    @Test
    @DisplayName("handles null without crashing")
    public void handlesNullSafely() {
        StatusValidator validator = new StatusValidator();               // arrange
        boolean result = validator.isValidTransition(null, "ACTIVE");    // act
        assertFalse(result);                                             // assert
    }
}
