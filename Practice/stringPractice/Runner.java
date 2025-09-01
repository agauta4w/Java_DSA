package Practice.stringPractice;

public class Runner {
    public static void main(String[] args) {
//        String a = " Ayush";
//        String b = " Ayush";
//        String c = a +b;
//        System.out.println(c.hashCode());
//        a = "Gautam";
//        String d= "Gautam";
//        System.out.println(a.hashCode());
//        System.out.println(d.hashCode());
//        System.out.println(a.hashCode());
//        System.out.println(b.hashCode());
//        System.out.println(a.equals(b));
//        System.out.println(a == b);

        // to create string having same values but diff location in string pool.

        String s = new String("Satish");
        String h = new String("Satish");
        System.out.println(s==h);
        System.out.println(s.equals(h));
        System.out.println(s.hashCode());
        System.out.println(h.hashCode());
        System.out.println(56);
        System.out.println("Gautam");
        Integer num = new Integer(45);
        System.out.println(num);
    }
}
