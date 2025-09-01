package Practice.javBasics;

// Reverse the given number and if number is trailing by 0 then remove zero and print only number between 1-9:

public class ReversNumber {
    public static void main(String[] args) {
        //int N = 9876;
        int N = 12321;
       // revNum(N);
        int result = reverseNum(N);
        //System.out.println(result);
        boolean res = checkPalindrom(N);
        System.out.println(res);
    }

    static int reverseNum(int num){
        int n ;
        int rev =0;
        while(num>0){
            n = num%10;
            rev = rev*10 + n;
            num = num/10;
        }
        return rev;
    }

    static boolean checkPalindrom(int number){
       int newNum = reverseNum(number);
        return newNum == number;
    }


    //this is first thinking by myself (shit)
    static void revNum(int Num){
        int n;
        while (Num > 0){
            n = Num%10;
            System.out.print(n);
            Num = Num/10;
        }
    }

}
