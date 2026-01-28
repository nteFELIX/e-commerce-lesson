package base_package;

public class Cashier extends Person {
    public Cashier(int id, String name) {
        super(id, name);
    }

    public void displayRole() {
        System.out.println(name + " is a Cashier.");
    }

    public void performDuties() {
        System.out.println(name + " sells products to customers.");
    }
}
