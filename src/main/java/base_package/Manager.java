package base_package;

import java.util.ArrayList;
import java.util.List;

public class Manager extends Person {
    private List<Product> inventory = new ArrayList<>();
    private List<Cashier> cashiers = new ArrayList<>();

    public Manager(int id, String name) {
        super(id, name);
    }

    public void addProduct(Product product) {
        inventory.add(product);
    }

    public void employCashier(Cashier cashier) {
        cashiers.add(cashier);
    }

    public List<Product> getInventory() {
        return inventory;
    }

    public void displayRole() {
        System.out.println(name + " is a Manager.");
    }

    public void performDuties() {
        System.out.println(name + " manages inventory and cashiers.");
    }
}
