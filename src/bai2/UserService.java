package bai2;

import java.util.Scanner;

public class UserService {
    public boolean checkRegistrationAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không được là số âm.");
        }

        if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }
}