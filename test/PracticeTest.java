import org.junit.jupiter.api.*;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PracticeTest {
    Practice practice = new Practice();

    @Test
    @DisplayName("khi n laqf số âmm")
    void setUp() {
        assertFalse(practice.isSnt(-5));
//        assertTrue(practice.isSnt(0));
    }

    @Test
    @DisplayName("khi n < 2")
    void test2 () {
        assertFalse((practice.isSnt(1)));
    }

    @Test
    @DisplayName("khi n = 2")
    void test3 () {
        assertFalse((practice.isSnt(2)));
    }


    @AfterEach
    void tearDown() {

    }

    @Test
    void snt() {
    }
}