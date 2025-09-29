package classesandobjects;

class Order {
    String orderName;
    String drinkName;
    double price;
    boolean isHot;
    char size;
    boolean toGo;

    Order(String orderName, String drinkName, double price, boolean isHot, char size, boolean toGo) {
        this.orderName = orderName;
        this.drinkName = drinkName;
        this.price = price;
        this.isHot = isHot;
        this.size = size;
        this.toGo = toGo;
    }
}

public class coffeeshop {
    public static void main(String[] args){
        Order elliot = new Order("Elliot", "Iced Matcha Latte", 6.99, false, 'L', false);
        Order kate = new Order("Kate", "Espresso", 4.99, true, 'M', true);
        Order allison = new Order("Allison", "Iced Mocha Latte", 7.99, false, 'L', false);

        System.out.println("Order for "+elliot.orderName+": "+elliot.drinkName+"\nSize: "+elliot.size+"\nIced?: "+elliot.isHot);
        System.out.println("Order for "+kate.orderName+": "+kate.drinkName+"\nSize: "+kate.size+"\nIced?: "+kate.isHot);
        System.out.println("Order for "+allison.orderName+": "+allison.drinkName+"\nSize: "+allison.size+"\nIced?: "+allison.isHot);
    }
}
