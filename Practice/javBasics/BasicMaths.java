package Practice.javBasics;


import static java.lang.Math.log10;

public class BasicMaths {
    public static void main(String[] args) {
//        int N = -7;
//        int countDigit =0;
//        while (N>0){
//            int n;
//            n = N%10;
//            N = N/10;
//            System.out.println(n);
//            countDigit++;
//        }
//        System.out.println("Total no of digit is : " + countDigit);
        int N = 9982;
        int count = (int) log10(N) + 1;
        System.out.println(count);
    }
}
