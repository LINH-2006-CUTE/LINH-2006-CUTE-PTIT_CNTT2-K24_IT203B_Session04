package bai5;

import java.util.Scanner;

enum Role { ADMIN, MODERATOR, USER }
enum Action { DELETE_USER, LOCK_USER, VIEW_PROFILE }
class User {
    private Role role;
    public User(Role role) { this.role = role; }
    public Role getRole() { return role; }
}