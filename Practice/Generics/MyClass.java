package Practice.Generics;

class Box<T>{

    private T content;

    public T getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "Box{" +
                "content=" + content +
                '}';
    }

    public void setContent(T content) {
        this.content = content;
    }

    public void printContent(){
        if(content ==null){
            System.out.println("Content is null");
        } else{
            System.out.println("Content type is :  "+ content.getClass().getTypeName());
        }
    }

}

public class MyClass {
    public static void main(String[] args) {
        Box<Integer> box1 = new Box<>();
        box1.setContent(10);
        box1.printContent();
        System.out.println(box1.toString());

        Box<String> box2 = new Box<>();
        box2.setContent("Hello Gautam");
        box2.printContent();
        System.out.println(box2.toString());

    }
}
