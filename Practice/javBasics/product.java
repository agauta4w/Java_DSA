package Practice.javBasics;

public class product {

    private String name;
    private String Desc;
    private int price;

    product(String name, String Desc, int price){
        this.name = name;
        this.Desc = Desc;
        this.price = price;

    }

    public product() {

    }

    @Override
    public String toString() {
        return "product{" +
                "name='" + name + '\'' +
                ", Desc='" + Desc + '\'' +
                ", price=" + price +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return Desc;
    }

    public void setDesc(String desc) {
        Desc = desc;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

