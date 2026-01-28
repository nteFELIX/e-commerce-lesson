package base_package;

public class Customer extends Person {
    public Customer(int id, String name) {
        super(id, name);
    }


    public void displayRole() {
        System.out.println(name + " is a Customer.");
    }

    public void performDuties() {
        System.out.println(name + " buys products.");
    }
}
