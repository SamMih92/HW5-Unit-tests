import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


public class PasswordCheckerTest {

    private PasswordChecker checker;

    @BeforeEach
    void setUp() {
        checker = new PasswordChecker(6, 3);
    }

    @Test
    @DisplayName("Проверка валидного пароля")
    void verify_ReturnsTrue_WhenPasswordIsValid() {

        //ARRANGE
        String password = "abc123";

        //ACT
        boolean result = checker.verify(password);

        //ASSERT
        Assertions.assertTrue(result);
    }

    @Test
    @DisplayName("Проверка невалидного пароля")
    void verify_ReturnsFalse_WhenPasswordIsTooShort() {

        //ARRANGE
        String password = "ab12";

        //ACT
        boolean result = checker.verify(password);

        //ASSERT
        Assertions.assertFalse(result);
    }

    @Test
    @DisplayName("Проверка правильности подсчета повторяющихся символов")
    void maxConsecutiveChar_ReturnsCorrectCount() {

        // ARRANGE
        String password = "aabbcccddddd";

        //ACT
        int maxConsecutive = PasswordChecker.MaxConsecutiveChar(password);

        //ASSERT
        Assertions.assertEquals(5, maxConsecutive);
    }
}
