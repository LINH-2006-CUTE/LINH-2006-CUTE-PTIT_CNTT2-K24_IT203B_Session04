package bai4;

import java.util.Scanner;

public class PasswordValidator {

    public String evaluatePasswordStrength(String password) {
        if (password == null || password.length() < 8) {
            if (password != null && password.length() < 8) {
                return "Yếu";
            }
            if (password == null) return "Yếu";
        }

        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        int score = 0;

        if (password.length() >= 8) {
            score++;
        }
        if (hasUpperCase) score++;
        if (hasLowerCase) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        if (score == 5) {
            return "Mạnh";
        } else if (score == 4) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }
}