package bai3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserProcessorTest {

    private UserProcessor emailProcessor;
    @BeforeEach
    void setUp() {
        emailProcessor = new UserProcessor();
    }

    @Test
    void testValidEmailWithAt() {
        String inputEmail = "user@gmail.com";
        String processedEmail = emailProcessor.processEmail(inputEmail);
        assertEquals("user@gmail.com", processedEmail, "Email hợp lệ ");
    }

    @Test
    void testInvalidEmail() {
        String inputEmail = "usergmail.com";
        assertThrows(IllegalArgumentException.class, () -> {
            emailProcessor.processEmail(inputEmail);
        }, "Email thiếu ký tự @");
    }


    @Test
    void testInvalidEmailEmpty() {
        String inputEmail = "";
        assertThrows(IllegalArgumentException.class, () -> {
            emailProcessor.processEmail(inputEmail);
        }, "Email trống ");
    }
}