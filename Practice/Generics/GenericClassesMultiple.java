package Practice.Generics;

class Toy<T,U>{
    private T first;
    private U second;

    public Toy(U second, T first) {
        this.second = second;
        this.first = first;
    }


    public void printType(){
            System.out.println("Type of first is : " + first.getClass().getTypeName());
            System.out.println("Type of second is : " + second.getClass().getTypeName());

        }

}


public class GenericClassesMultiple {
    public static void main(String[] args) {
        Toy<Integer, String>  t1 = new Toy<>("Ayush", 100);
        t1.printType();

        Toy<Boolean, Float>  t2 = new Toy<>(3.4f, true);
        t2.printType();

    }
}
