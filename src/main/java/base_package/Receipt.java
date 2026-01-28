package base_package;

import java.util.List;

public class Receipt {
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
        System.out.println("base_package.Customer: " + customer.getName());
        System.out.println("base_package.Cashier: " + cashier.getName());
        System.out.println("Products:");
        for (Product p : productList) {
            System.out.println(" - " + p.getName() + " $" + p.getPrice());
        }
        System.out.println("Total: $" + totalAmount);
        System.out.println("----------------------\n");
    }
}
