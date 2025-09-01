package Practice.javBasics;


// An Armstrong number (also known as a narcissistic number or a pluperfect digital invariant)
// is a number that is equal to the sum of its own digits, each raised to the power of the number
// of digits in the number.

public class ArmstrongNum {
    public static void main(String[] args) {

        int ArmstrongOrNot = 152;
        boolean result = checkArm(ArmstrongOrNot);
        System.out.println(result);
    }

    static boolean checkArm(int num){
        int sum =0;
        int duplicate = num;
        while (num > 0){
            int n = num % 10;
            int cube = n*n*n;
            sum += cube;
            num = num/10;
        }
        return sum == duplicate;
    }
}
