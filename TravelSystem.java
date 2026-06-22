package BankAccount;

class Travel {
    String destination;
    int days;
    double cost;

    void setDetails(String dest, int d, double c) {
        destination = dest;
        days = d;
        cost = c;
    }

    void displayDetails() {
        System.out.println("Destination: " + destination);
        System.out.println("Number of Days: " + days);
        System.out.println("Total Cost: " + cost);
    }
}

public class TravelSystem {
    public static void main(String[] args) {

        Travel t1 = new Travel();
        t1.setDetails("Goa", 3, 15000);

        Travel t2 = new Travel();
        t2.setDetails("Manali", 5, 25000);

        t1.displayDetails();
        System.out.println("------------");
        t2.displayDetails();
    }
}