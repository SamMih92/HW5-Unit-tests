public class PasswordChecker {

    protected int passwordLength = -1;
    protected int repetitionOfSymbols = -1;

    public PasswordChecker(int passwordLength, int repetitionOfSymbols) {
        this.passwordLength = passwordLength;
        this.repetitionOfSymbols = repetitionOfSymbols;
    }

    public void setPasswordLength(int passwordLength) {
        if (passwordLength < 0) {
            throw new IllegalArgumentException(String.valueOf(passwordLength));
        }
        this.passwordLength = passwordLength;
    }

    public void setRepetitionOfSymbols(int repetitionOfSymbols) {
        if (repetitionOfSymbols <= 0) {
            throw new IllegalArgumentException(String.valueOf(repetitionOfSymbols));
        }
        this.repetitionOfSymbols = repetitionOfSymbols;
    }

    public boolean verify(String password) {
        if (this.passwordLength == -1 || this.repetitionOfSymbols == -1) {
            throw new IllegalStateException();
        }
        if (password.length() >= passwordLength && MaxConsecutiveChar(password) < repetitionOfSymbols) {
            return true;
        } return false;
    }

    public static int MaxConsecutiveChar(String password) {
        if (password.isEmpty()) {
            return 0;
        }

        int maxCount = 1;
        int currentCount = 1;

        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i) == password.charAt(i-1)) {
                currentCount++;
                maxCount = Math.max(maxCount, currentCount);
            } else {
                currentCount = 1;
            }
        }

        return maxCount;
    }

}
