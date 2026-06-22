package BankAccount;

class Order {
    int orderId;
    String foodItem;
    double price;

    void placeOrder(int id, String item, double p) {
        orderId = id;
        foodItem = item;
        price = p;
    }

    void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Price: " + price);
    }
}

public class Swiggy {
    public static void main(String[] args) {

        Order o1 = new Order();
        o1.placeOrder(101, "Burger", 150);

        Order o2 = new Order();
        o2.placeOrder(102, "Pizza", 300);

        o1.displayOrder();
        System.out.println("------------");
        o2.displayOrder();
    }
}