package Practice.javBasics;

public class Factorial {
    public static void main(String[] args) {
        int num = 10;
//        int result = factorial(num);
//        System.out.println(result);
        int recursiveResult = factorialUsingRecursion(num);
        System.out.println(recursiveResult);

    }
    public static int factorial(int n){
        int ans =1;
        for (int i =1; i<=n; i++){
            ans = ans*i;
        }
        return ans;
    }

    // recursive way

    public static int factorialUsingRecursion(int n ){
        if ( n ==0){
            return 1;
        }
        return  n * factorial(n-1);
    }

}

