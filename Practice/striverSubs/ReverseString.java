package Practice.striverSubs;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ReverseString {
    public static void main(String[] args) {
        String name = "Gautam";
        System.out.println(frequencySort(name));

        String originalString = "Java Programming";
        String reversedString = "";

        for (int i = originalString.length() - 1; i >= 0; i--) {
            reversedString = reversedString + originalString.charAt(i);
        }
        System.out.println("Original String: " + originalString);
        System.out.println("Reversed String: " + reversedString);


    }

    public static List<Character> frequencySort(String s) {
        // Your code goes here
        int len = s.length();

        List<Character> res = new ArrayList<>(10);

        char[] stringTOchar = s.toCharArray();
        for(char c : stringTOchar){
            res.add(c);
        }
        Collections.reverse(res);
        return res;

    }

//    public static String revUsingString(String s){
//        String res = "";
//        for (int i = s.length()-1; i >0;i--){
//            res +=
//        }
//        return null;
//    }
}
