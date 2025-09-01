package Practice.javBasics;

public class LargestDigitofNum {
    public static void main(String[] args) {
        int n = 96545678;
        int res = largestDigit(n);
        System.out.println(res);
    }

    public static int largestDigit(int n) {
        int result = 0;
        if (n >= 1 && n < 10) {
            result = n;
            return result;
        }
        while (n > 0) {
            int digit = n % 10; // to get last digit

            if (result < digit) {
                result = digit;
            }
            n = n / 10;  // returns updated number after removing last digit
        }
        return result;
    }
}
