package bai3;

import java.util.Scanner;

public class UserProcessor {
    public String processEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email không được để trống");
        }
        int atSymbolIndex = email.indexOf('@');
        if (atSymbolIndex <= 0 || atSymbolIndex == email.length() - 1) {
            throw new IllegalArgumentException("Định dạng email không hợp lệ.");
        }

        String domain = email.substring(atSymbolIndex + 1);
        if (domain.isEmpty()) {
            throw new IllegalArgumentException("Định dạng email không hợp lệ (thiếu tên miền).");
        }

        return email.toLowerCase();
    }
}