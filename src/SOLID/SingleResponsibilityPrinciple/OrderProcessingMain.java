
package SOLID.SingleResponsibilityPrinciple;

import java.util.*;

class InventoryManager {

    private final Map<String, Integer> stock = new HashMap<>();

    public InventoryManager() {
        stock.put("LAPTOP", 10);
        stock.put("PHONE", 25);
        stock.put("TABLET", 15);
    }

    public boolean hasStock(String productId, int quantity) {
        int available = stock.getOrDefault(productId, 0);
        return available >= quantity;
    }

    public void reduceStock(String productId, int quantity) {
        int currentStock = stock.getOrDefault(productId, 0);
        int updatedStock = currentStock - quantity;
        stock.put(productId, updatedStock);
    }

    public int stockOf(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}

class NotificationService {

    private final List<String> messages = new ArrayList<>();

    public void sendConfirmation(String email, String orderId, double total) {

        String message = String.format(
                Locale.US,
                "EMAIL %s | %s confirmed | total $%.2f",
                email, orderId, total
        );

        messages.add(message);
    }

    public String[] confirmations() {
        return messages.toArray(new String[0]);
    }
}

class OrderProcessor {

    private final InventoryManager inventory;
    private final NotificationService notification;

    private int orderCounter = 0;

    // Default constructor
    public OrderProcessor() {
        this(new InventoryManager(), new NotificationService());
    }

    // Parameterized constructor
    public OrderProcessor(
            InventoryManager inventory,
            NotificationService notification
    ) {
        this.inventory = inventory;
        this.notification = notification;
    }

    private boolean validEmail(String email) {
        if (email == null) return false;

        int at = email.indexOf('@');
        return at > 0 && at < email.length() - 1;
    }

    private double unitPrice(String productId) {
        if (productId.equals("LAPTOP")) return 1000.0;
        if (productId.equals("PHONE")) return 500.0;
        if (productId.equals("TABLET")) return 300.0;
        return 0.0;
    }

    public String placeOrder(
            String productId,
            int quantity,
            String customerEmail
    ) {

        // 1. Validate order
        if (productId == null || productId.isEmpty()
                || quantity <= 0 || !validEmail(customerEmail)) {
            return "INVALID_ORDER";
        }

        // 2. Check stock
        if (!inventory.hasStock(productId, quantity)) {
            return "OUT_OF_STOCK";
        }

        // 3. Calculate total
        double total = unitPrice(productId) * quantity;

        // 4. Reduce stock
        inventory.reduceStock(productId, quantity);

        // 5. Generate order ID
        orderCounter++;
        String orderId = "ORD-" + orderCounter;

        // 6. Send confirmation
        notification.sendConfirmation(
                customerEmail, orderId, total
        );

        return orderId;
    }

    public int stockOf(String productId) {
        return inventory.stockOf(productId);
    }

    public int orderCount() {
        return orderCounter;
    }

    public String[] confirmations() {
        return notification.confirmations();
    }
}

public class OrderProcessingMain {

    public static void main(String[] args) {

        OrderProcessor processor = new OrderProcessor();

        // Successful order
        System.out.println(
                processor.placeOrder("LAPTOP", 2, "test@gmail.com")
        );

        // Out of stock
        System.out.println(
                processor.placeOrder("PHONE", 30, "test@gmail.com")
        );

        // Another successful order
        System.out.println(
                processor.placeOrder("TABLET", 1, "user@gmail.com")
        );

        // Check stock
        System.out.println("Laptop Stock: " + processor.stockOf("LAPTOP"));
        System.out.println("Phone Stock: " + processor.stockOf("PHONE"));
        System.out.println("Tablet Stock: " + processor.stockOf("TABLET"));

        // Successful order count
        System.out.println("Order Count: " + processor.orderCount());

        // Confirmation history
        System.out.println("\nConfirmations:");

        for (String message : processor.confirmations()) {
            System.out.println(message);
        }
    }
}
