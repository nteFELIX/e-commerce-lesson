import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

    abstract class Person {
        protected int id;
        protected String name;

        public Person(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id; }
        public String getName() {
            return name; }

        public abstract void displayRole();
        public abstract void performDuties();
    }

    class Product {
        private int id;
        private String name;
        private double price;
        private int quantity;

        public Product(int id, String name, double price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public int getId() {
            return id; }
        public String getName() {
            return name; }
        public double getPrice() {
            return price; }
        public int getQuantity() {
            return quantity; }

        public void setQuantity(int quantity) { this.quantity = quantity; }

        public String toString() {
            return id + " - " + name + " ($" + price + ") Stock: " + quantity;
        }
    }


    class Customer extends Person {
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

    class Cashier extends Person {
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

    class Manager extends Person {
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

        public List<Product> getInventory() { return inventory; }

        public void displayRole() {
            System.out.println(name + " is a Manager.");
        }

        public void performDuties() {
            System.out.println(name + " manages inventory and cashiers.");
        }
    }

    class Receipt {
        private int receiptId;
        private List<Product> productList;
        private double totalAmount;
        private Cashier cashier;
        private Customer customer;

        public Receipt(int receiptId, List<Product> productList, double totalAmount, Cashier cashier, Customer customer) {
            this.receiptId = receiptId;
            this.productList = productList;
            this.totalAmount = totalAmount;
            this.cashier = cashier;
            this.customer = customer;
        }

        public void printReceipt() {
            System.out.println("\n--- Receipt #" + receiptId + " ---");
            System.out.println("Customer: " + customer.getName());
            System.out.println("Cashier: " + cashier.getName());
            System.out.println("Products:");
            for (Product p : productList) {
                System.out.println(" - " + p.getName() + " $" + p.getPrice());
            }
            System.out.println("Total: $" + totalAmount);
            System.out.println("----------------------\n");
        }
    }

    public class Main{
        public static void main(String[] args) {
            Manager manager = new Manager(1, "Alice");
            Cashier cashier = new Cashier(2, "Bob");
            Customer customer = new Customer(3, "Charlie");


            manager.addProduct(new Product(101, "Laptop", 1200.0, 5));
            manager.addProduct(new Product(102, "Phone", 800.0, 10));
            manager.employCashier(cashier);

            Scanner sc = new Scanner(System.in);
            List<Product> cart = new ArrayList<>();

            System.out.println("Welcome to Console E-Commerce!");
            System.out.println("Available Products:");
            for (Product p : manager.getInventory()) {
                System.out.println(p);
            }

            while (true) {
                System.out.print("Enter product ID to buy (0 to checkout): ");
                int id = sc.nextInt();
                if (id == 0) break;

                Product selected = null;
                for (Product p : manager.getInventory()) {
                    if (p.getId() == id && p.getQuantity() > 0) {
                        selected = p;
                        break;
                    }
                }

                if (selected != null) {
                    cart.add(new Product(selected.getId(), selected.getName(), selected.getPrice(), 1));
                    selected.setQuantity(selected.getQuantity() - 1);
                    System.out.println(selected.getName() + " added to cart.");
                } else {
                    System.out.println("Invalid ID or out of stock.");
                }
            }

            if (!cart.isEmpty()) {
                double total = 0;
                for (Product p : cart) total += p.getPrice();
                Receipt receipt = new Receipt(new Random().nextInt(1000), cart, total, cashier, customer);
                receipt.printReceipt();
            } else {
                System.out.println("No products purchased.");
            }
// about to print
            System.out.println("Remaining Inventory:");
            for (Product p : manager.getInventory()) {
                System.out.println(p);
            }
        }
    }



