package Practice.stringPractice;

public class PalindromeCheck {
    public static void main(String[] args) {
        String name = "abcba";
        boolean ans = isPal(name);
        System.out.println(ans);

    }

    public static boolean isPal(String inp){
         inp = inp.toLowerCase();
        int strLen = inp.length();
        char start = inp.charAt(0);
        char end = inp.charAt(strLen -1);

        for (int i =0; i < strLen/2 ; i ++){
            if (start == end){
                return true;
            }
            start++;
            end--;
        }
        return false;
    }

}
