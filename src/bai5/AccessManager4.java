package bai5;

import java.util.Scanner;
public class AccessManager4 {
    public boolean canPerformAction(User user, Action action) {
        Role role = user.getRole();

        switch (action) {
            case DELETE_USER:
                return role == Role.ADMIN;
            case LOCK_USER:
                return role == Role.ADMIN || role == Role.MODERATOR;
            case VIEW_PROFILE:
                return true;
            default:
                return false;
        }
    }
}