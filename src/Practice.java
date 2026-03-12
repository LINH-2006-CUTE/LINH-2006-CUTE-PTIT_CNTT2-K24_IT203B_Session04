import java.util.Scanner;

public class Practice {
    //phương thức kiểm tra số nguyên tố
    public boolean isSnt(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    // phương thức tính số fibonacci thứ n
    //  xây dựng các test case cho tất cả các trường hợp có thể xảy ra của 2 phương thức
}



