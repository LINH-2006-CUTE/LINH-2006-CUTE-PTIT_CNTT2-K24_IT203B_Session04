package bai2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    UserService service = new UserService();

    @Test
    void testCase_age18_shouldReturnTrue() {
        int age = 18;
        boolean result = service.checkRegistrationAge(age);

        // Assert: Kiểm tra kết quả (Mong đợi là true)
        assertEquals(true, result, "Tuổi 18 phải được chấp nhận");
    }

    @Test
    void testCase_age17_shouldReturnFalse() {
        int age = 17;
        boolean result = service.checkRegistrationAge(age);
        assertEquals(false, result, "Tuổi 17 chưa đủ điều kiện");
    }

}