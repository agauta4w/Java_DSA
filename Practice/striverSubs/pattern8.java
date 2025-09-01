package Practice.striverSubs;

public class pattern8 {
    public static void main(String[] args) {

    }

    public static void pattern6print(int n){
        for (int i = 1; i <= n; i++) {

            for(int j = 1; j <= (i-2); j++){
                System.out.print(" ");
            }

            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
