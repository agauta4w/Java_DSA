package Practice.LC;
import java.lang.Math;

public class PowofTwoCheck {
    public static void main(String[] args) {

    }
    public boolean isPowerOfTwo(int n) {
        if(n <1)
            return false;
        return ((n & (n-1)) == 0);
    }
}
