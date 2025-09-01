package Practice.Generics;

public class GenericMethods {

//    public static int getFirst(int[] array){
//        if(array == null || array.length ==0){
//            return 0;
//        }
//        return array[0];
//    }

    public static <T> T getFirst(T[] array){
        if(array == null || array.length ==0){
            return null;
        }
        return array[0];
    }


    public static void main(String[] args) {
        int[] arr1 = {45,22,34,12};
        Integer[] arr = {07,12,22};
        String[] str  = {"Gautam", "Sharma", "Hello"};
        System.out.println("First Element of the Array is : " + getFirst(arr));
        System.out.println("First Element of the Array is : " + getFirst(str));
    }

}
