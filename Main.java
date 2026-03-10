import java.util.ArrayList;
import java.util.Scanner;

// Item class
class Item {
    String name;
    double price;

    Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " - $" + price;
    }
}

// OrderItem class to track the individual item status
class OrderItem {
    Item item;
    String status;

    OrderItem(Item item, String status) {
        this.item = item;
        this.status = status;
    }

    @Override
    public String toString() {
        return item.toString() + " - Status: " + status;
    }
}

// Order class
class Order {
    ArrayList<OrderItem> orderItems;

    Order(ArrayList<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}

// Main E-Commerce Class
public class Main {
    static ArrayList<String> users = new ArrayList<>();
    static ArrayList<Item> inventory = new ArrayList<>();
    static ArrayList<Order> orders = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<OrderItem> purchasedItems = new ArrayList<>();

    // Register Module
    public static void registerUser() {
        System.out.println("---- Register a New User ----");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        users.add(username);
        System.out.println("User '" + username + "' registered successfully.");
        viewItems();
    }

    // View Items Module (No Tracking Status Displayed)
    public static void viewItems() {
        System.out.println("---- View Available Items ----");
        if (inventory.isEmpty()) {
            System.out.println("No items available.");
            return;
        } else {
            System.out.println("Displaying items...");
            // Show items without any tracking status
            for (int i = 0; i < inventory.size(); i++) {
                System.out.println(inventory.get(i));  // Only the name and price, no tracking status shown
            }
        }
        purchaseItems();
    }

    // Purchase Module
    public static void purchaseItems() {
        System.out.println("---- Purchase Items ----");
        if (inventory.isEmpty()) {
            System.out.println("No items available for purchase.");
            return;
        }

        System.out.print("Enter the name of the item you'd like to purchase: ");
        String itemName = scanner.nextLine().trim();
        Item foundItem = null;
        int itemIndex = -1;

        // Find the item in the inventory
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).name.equalsIgnoreCase(itemName)) {
                foundItem = inventory.get(i);
                itemIndex = i;
                break;
            }
        }

        if (foundItem != null) {
            // Determine the tracking status based on whether the item is odd or even indexed
            String status = (itemIndex % 2 == 0) ? "Tracked" : "Not Tracked"; // Odd positions (1st, 3rd, etc.) are "Tracked"
            
            if (status.equals("Not Tracked")) {
                System.out.println("Item '" + foundItem.name + "' is marked as 'Not Tracked'.");
                System.out.println("Exiting the purchase process.");
                quitProgram();  // Quit if it's an even-indexed (Not Tracked) item
            } else {
                System.out.println("Item '" + foundItem.name + "' is marked as 'Tracked'. Proceeding with the purchase.");
                purchasedItems.add(new OrderItem(foundItem, "Tracked"));
                orders.add(new Order(new ArrayList<>(purchasedItems)));
                purchasedItems.clear();
            }
        } else {
            System.out.println("Item not found. Please try again.");
        }

        trackOrders();
    }

    // Track Orders Module
    public static void trackOrders() {
        System.out.println("---- Track Orders ----");
        if (orders.isEmpty()) {
            System.out.println("No orders placed yet.");
            quitProgram();
            return;
        }

        // Iterate over each order
        for (int j = 0; j < orders.size(); j++) {
            Order order = orders.get(j);
            System.out.println("Order " + (j + 1) + ":");

            // Display the items and their tracking status
            for (OrderItem orderItem : order.orderItems) {
                System.out.println(orderItem);
            }
        }

        // After tracking orders, ask if the user wants to add an item
        askAddItem();
    }

    // Ask to Add an Item
    public static void askAddItem() {
        System.out.print("Would you like to add an item? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("yes")) {
            addItem();
        } else {
            System.out.println("Thank you for your purchase! Welcome back!");
            quitProgram();
        }
    }

    // Add Item Module
    public static void addItem() {
        System.out.println("---- Add Item to Inventory ----");
        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();
        double price = 99.99; // Default price for new items

        inventory.add(new Item(name, price));
        System.out.println("Item '" + name + "' added to the inventory with a price of $" + price + ".");
        askAddItem();
    }

    // Quit Program Method
    public static void quitProgram() {
        System.out.println("Thank you for your purchase! Goodbye!");
        scanner.close();
        System.exit(0);
    }

    // Main Method
    public static void main(String[] args) {
        // Adding some initial items to inventory
        inventory.add(new Item("Laptop", 999.99));
        inventory.add(new Item("Smartphone", 499.99));
        inventory.add(new Item("Headphones", 199.99));
        inventory.add(new Item("Tablet", 299.99));
        inventory.add(new Item("Smartwatch", 199.99));
        inventory.add(new Item("Camera", 799.99));
        inventory.add(new Item("Bluetooth Speaker", 149.99));
        inventory.add(new Item("Monitor", 199.99));
        inventory.add(new Item("Keyboard", 49.99));  // Add the "Keyboard" item here

        // Start the process
        System.out.println("Welcome to the E-Commerce Platform!");
        System.out.println("Please register or login to continue.");

        // Register a user and start interaction
        registerUser();
}
}