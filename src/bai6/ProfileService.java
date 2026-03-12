package bai6;

import java.util.Scanner;


import java.time.LocalDate;
import java.util.List;

public class ProfileService {
    public User updateProfile(User existingUser, User newProfile, List<User> allUsers) {
        if (newProfile.getBirthDate().isAfter(LocalDate.now())) {
            return null;
        }

        for (User u : allUsers) {
            if (u.getEmail().equals(newProfile.getEmail()) && !u.getId().equals(existingUser.getId())) {
                return null;
            }
        }
        existingUser.setBirthDate(newProfile.getBirthDate());
        existingUser.setEmail(newProfile.getEmail());
        return existingUser;
    }
}