package bai6;

import java.util.Scanner;

import java.time.LocalDate;

public class User {
    private int id;
    private String email;
    private LocalDate birthDate;

    public User(int id, String email, LocalDate birthDate) {
        this.id = id;
        this.email = email;
        this.birthDate = birthDate;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}