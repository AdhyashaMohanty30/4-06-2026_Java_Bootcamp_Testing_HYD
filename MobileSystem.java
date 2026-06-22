package BankAccount;

class Mobile {
    String brand;
    double price;

    void setDetails(String b, double p) {
        brand = b;
        price = p;
    }

    void display() {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Price: " + price);
    }
}

public class MobileSystem {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.setDetails("Samsung", 25000);

        Mobile m2 = new Mobile();
        m2.setDetails("Apple", 80000);

        m1.display();
        System.out.println("------------");
        m2.display();
    }
}