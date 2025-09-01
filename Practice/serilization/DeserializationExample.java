package Practice.serilization;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializationExample {
    public static void main(String[] args) 
                            throws Exception {
        
        FileInputStream fileInputStream = 
            new FileInputStream("Rectangle.ser");
        
        ObjectInputStream objectInputStream = 
            new ObjectInputStream(fileInputStream);

        Rectangle rectangle = 
            (Rectangle) objectInputStream.readObject(); 
        
        objectInputStream.close();

        System.out.println(
            "Length: " + rectangle.length);   // 5
        System.out.println(
            "Breadth: " + rectangle.breadth); // 6
        System.out.println(
            "Area: " + rectangle.area);       // 30
    }
}