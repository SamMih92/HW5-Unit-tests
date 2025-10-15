import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class PasswordCheckerTestHamcreast {

    private PasswordChecker checker;

    @BeforeEach
    void setUp() {
        checker = new PasswordChecker(6, 3);
    }

    @Test
    @DisplayName("Проверка валидного пароля")
    void verify_ReturnsTrue_WhenPasswordIsValid() {
        String password = "abc123";
        boolean result = checker.verify(password);
        assertThat(result, is(true));
    }

    @Test
    @DisplayName("Проверка невалидного пароля")
    void verify_ReturnsFalse_WhenPasswordIsTooShort() {
        String password = "ab12";
        boolean result = checker.verify(password);
        assertThat(result, is(false));
    }

    @Test
    @DisplayName("Проверка правильности подсчета повторяющихся символов")
    void maxConsecutiveChar_ReturnsCorrectCount() {
        String password = "aabbcccddddd";
        int maxConsecutive = PasswordChecker.MaxConsecutiveChar(password);
        assertThat(maxConsecutive, equalTo(5));
    }

    @Test
    @DisplayName("Проверка ошибки выставления отрицательной длины пароля")
    void setPasswordLength_ThrowsException_WhenNegativeValue() {
        IllegalArgumentException exception = org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> checker.setPasswordLength(-1)
        );
        assertThat(exception.getMessage(), is("-1"));
    }

    @Test
    @DisplayName("Проверка ошибки выставления отрицательной длины повторяющихся символов")
    void setRepetitionOfSymbols_ThrowsException_WhenNegativeValue() {
        IllegalArgumentException exception = org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> checker.setRepetitionOfSymbols(-1)
        );
        assertThat(exception.getMessage(), is("-1"));
    }


}

