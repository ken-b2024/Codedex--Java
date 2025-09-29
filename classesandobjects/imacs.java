package classesandobjects;

class Product {
    String name;
    double price;
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class imacs {
    public static void main(String[] args) {
        Product tech1 = new Product("iMac", 1599.99);
        Product fit1 = new Product("Jeans", 19.99);

        System.out.println("Item: "+tech1.name+" Price: "+tech1.price);
        System.out.println("Item: "+fit1.name+" Price: "+fit1.price);
    }
}
