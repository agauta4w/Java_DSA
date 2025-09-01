package Practice.javBasics;

public class AllDivisors {
    public static void main(String[] args) {

        int num = 36;
        allDivisors(num);
    }
// brute force method by myself without watching tutorial. (noob xD)
    static void allDivisors (int num) {
        int n = 1;
        while (n <= num) {
            if (num % n == 0) {
                System.out.println(n);
            }
            n++;
        }
    }
}
