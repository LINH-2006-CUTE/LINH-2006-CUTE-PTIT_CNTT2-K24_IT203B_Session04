import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
@DisplayName("Case1 ")
void sum1 () {
    // gia tri mong muon 2

}
    @BeforeEach
    void setUp() {
        System.out.println("bi for ");
    }

    @AfterEach
    void tearDown() {
        System.out.println("after  ..");
    }

    @Test
    void sum() {
        System.out.println("test sum");
    }
}