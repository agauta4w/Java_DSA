package Practice.java8andFunctionalProgramming_Practice;

@FunctionalInterface
public interface MyInterface {

    abstract void myName();

    public static String sayBye(String name) {
        System.out.println("Bye" + name);
        return name;
    }

    default void sayHi(){
        System.out.println("Hello" + sayBye("Satish"));
    }

}
