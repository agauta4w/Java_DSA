package Practice.arraysPractice;

public class BinarySearchGFG {
    public static void main(String[] args) {
        int[] arr= {1, 2,  2, 3, 3,4,5};
        System.out.println(binarysearch(arr,4));

    }

    public static int binarysearch(int[] arr, int k) {
        int start = 0;
        int end = arr.length -1;
        while (start <= end){
            int mid = start + (end - start)/2;
            if (k > arr[mid]){
                start = mid;
            } else if ( k < arr[mid]){
                end = mid-1;
            }
            else {
                return mid +1;
            }

        }
        return -1;
    }
}
