import base_package.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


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



