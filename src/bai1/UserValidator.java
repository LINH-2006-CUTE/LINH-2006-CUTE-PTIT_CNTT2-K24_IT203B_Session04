package bai1;

import java.util.Scanner;

public class UserValidator {
    public static boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        int len = username.length();
        if (len < 6 || len > 20) {
            return false;
        }
        if (username.contains(" ")) {
            return false;
        } else {
            return true;
        }
    }
}