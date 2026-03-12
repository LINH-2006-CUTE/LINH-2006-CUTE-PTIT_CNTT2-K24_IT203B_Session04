package bai1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {

    @Test
    void tc01() {
        String input = "user123";
        boolean result = UserValidator.isValidUsername(input);
        assertTrue(result);
    }

    @Test
    void tc02() {
        String input = "abc";
        boolean result = UserValidator.isValidUsername(input);
        assertFalse(result);
    }

    @Test
    void tc03() {
        String input = "user name";
        boolean result = UserValidator.isValidUsername(input);
        assertFalse(result);
    }
}