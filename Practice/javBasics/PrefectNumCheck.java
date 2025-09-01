package Practice.javBasics;

import java.util.ArrayList;


// A perfect number in Java, and mathematically, is a positive integer
// that is equal to the sum of its proper positive divisors (divisors
// excluding the number itself).


public class PrefectNumCheck {
    public static void main(String[] args) {
        int n = 44497;
        boolean result = perfCheck(n);
        System.out.println(result);

    }

    public static boolean perfCheck(int n ){
        ArrayList<Integer> arr = new ArrayList<Integer>(n);
        int sum =0;
        for (int i =1 ; i < n ; i ++){
            if(n%i==0){
                arr.add(i);
            }
        }
        for (Integer integer : arr) {
            sum += integer;
        }
        return sum == n;
    }

}
