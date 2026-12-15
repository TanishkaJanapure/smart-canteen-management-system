
package com.canteen;

import com.canteen.dao.UserDAO;
import com.canteen.model.*;
import com.canteen.service.*;
import java.time.format.DateTimeFormatter;

import java.math.BigDecimal;
import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final UserService userService = new UserService();
    private static final FoodService foodService = new FoodService();
    private static final InventoryService inventoryService = new InventoryService();
    private static final OrderService orderService = new OrderService();
    private static final UserDAO userDAO = new UserDAO();
    private static final PurchaseService purchaseService = new PurchaseService();
private static final WasteService wasteService = new WasteService();
private static final ReportService reportService = new ReportService();
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     SMART CANTEEN MANAGEMENT");
        System.out.println("==================================");

        while (true) {
            System.out.println("\n1. Student");
            System.out.println("2. Admin");
            System.out.println("0. Exit");

            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> studentMenu();
                    case 2 -> adminLogin();
                    case 0 -> {
                        System.out.println("Thank you for using Smart Canteen!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    // ================= STUDENT MENU =================

    private static void studentMenu() throws Exception {

    while (true) {
        System.out.println("\n--- STUDENT MENU ---");
        System.out.println("1. Register");
        System.out.println("2. Student Login");
        System.out.println("0. Back");

        int choice = readInt("Enter choice: ");

        switch (choice) {
            case 1 -> registerStudent();

            case 2 -> {
                User user = loginUser();

                if (user != null) {
                    if (!"STUDENT".equalsIgnoreCase(user.getRole())) {
                        System.out.println("This account is not a student account.");
                    } else {
                        System.out.println("Welcome, " + user.getName() + "!");
                        studentDashboard(user);
                    }
                }
            }

            case 0 -> { return; }

            default -> System.out.println("Invalid choice!");
        }
    }
}


    private static void registerStudent() throws Exception {

        User user = new User();

        System.out.print("Enter name: ");
        user.setName(sc.nextLine());

        System.out.print("Enter email: ");
        user.setEmail(sc.nextLine());

        System.out.print("Enter password: ");
        user.setPassword(sc.nextLine());

        System.out.print("Enter phone: ");
        user.setPhone(sc.nextLine());

        user.setRole("STUDENT");

        if (userService.register(user)) {
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed. Email may already exist.");
        }
    }
    // Common login method
private static User loginUser() {

    System.out.print("Enter email: ");
    String email = sc.nextLine();

    System.out.print("Enter password: ");
    String password = sc.nextLine();

    User user = userService.login(email, password);

    if (user == null) {
        System.out.println("Invalid email or password.");
    }

    return user;
}

// Student dashboard
private static void studentDashboard(User user) throws Exception {

    while (true) {
       System.out.println("\n--- STUDENT DASHBOARD ---");
System.out.println("Welcome, " + user.getName());
System.out.println("1. Place Order");
System.out.println("2. View Order History");
System.out.println("0. Logout");

        int choice = readInt("Enter choice: ");

        switch (choice) {
    case 1 -> placeOrder(user);
    case 2 -> viewOrderHistory(user);
    case 0 -> {
        System.out.println("Logged out successfully.");
        return;
    }
    default -> System.out.println("Invalid choice!");
}
    }
}

private static void viewOrderHistory(User user) {

    List<Order> orders =
            orderService.getOrdersByUserId(user.getUserId());

    System.out.println("\n---------- MY ORDER HISTORY ----------");

    if (orders.isEmpty()) {
        System.out.println("You have not placed any orders yet.");
        return;
    }

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    System.out.printf("%-10s %-20s %-15s %-15s%n",
            "Order ID", "Date", "Total (Rs.)", "Status");

    for (Order order : orders) {
        System.out.printf("%-10d %-20s %-15s %-15s%n",
                order.getOrderId(),
                order.getOrderDate().format(formatter),
                order.getTotalAmount(),
                order.getStatus());
    }

    System.out.println("---------------------------------------");
}

// Admin login
private static void adminLogin() throws Exception {

    System.out.println("\n--- ADMIN LOGIN ---");

    User user = loginUser();

    if (user == null) {
        return;
    }

    if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
        System.out.println("Access denied! Admin account required.");
        return;
    }

    System.out.println("Admin login successful. Welcome, " + user.getName() + "!");
    adminMenu();
}

    // ================= DISPLAY FOOD MENU =================

    private static void displayFoodMenu() throws Exception {

        List<FoodItem> foods = foodService.getMenu();

        System.out.println("\n---------- FOOD MENU ----------");
        System.out.printf("%-10s %-25s %-12s%n",
                "Food ID", "Food Name", "Price");

        for (FoodItem food : foods) {
            System.out.printf("%-10d %-25s Rs. %-8s%n",
                    food.getFoodId(),
                    food.getFoodName(),
                    food.getPrice());
        }

        System.out.println("--------------------------------");
    }

    // ================= PLACE ORDER =================

    private static void placeOrder(User user) throws Exception {

        Map<Integer, Integer> cart = new LinkedHashMap<>();

        while (true) {

            displayFoodMenu();

            int foodId = readInt("Enter Food ID (0 to finish): ");

            if (foodId == 0) {
                break;
            }

            int quantity = readInt("Enter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be positive.");
                continue;
            }

            cart.merge(foodId, quantity, Integer::sum);

            System.out.println("Item added to cart!");
        }

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\nPlacing your order...");

        int orderId = orderService.placeOrder(
                user.getUserId(), cart);

        if (orderId > 0) {
            System.out.println("Your order has been confirmed!");
        }
    }

    // ================= ADMIN MENU =================

    private static void adminMenu() throws Exception {

        while (true) {

            System.out.println("\n---------- ADMIN MENU ----------");
            System.out.println("1. View Food Menu");
            System.out.println("2. Add Food Item");
            System.out.println("3. View Inventory");
            System.out.println("4. View Low Stock Items");
            System.out.println("5. Record Purchase");
            System.out.println("6. Record Waste");
            System.out.println("7. View All Reports");
            System.out.println("8. View All Orders");
            System.out.println("9. Update Order Status");
            System.out.println("0. Back");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1 -> displayFoodMenu();

                case 2 -> addFood();

                case 3 -> viewInventory();

                case 4 -> viewLowStock();
                case 5 -> recordPurchase();
                case 6 -> recordWaste();
                case 7 -> reportService.showAllReports();
                case 8 -> viewAllOrders();
                case 9 -> updateOrderStatus();
                case 0 -> {
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void viewAllOrders() {

    List<Order> orders = orderService.getAllOrdersWithUserDetails();

    System.out.println("\n================ ALL STUDENT ORDERS ================");

    if (orders.isEmpty()) {
        System.out.println("No orders found.");
        return;
    }

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    System.out.printf("%-10s %-20s %-20s %-15s %-15s%n",
            "Order ID", "Student Name", "Date",
            "Total (Rs.)", "Status");

    for (Order order : orders) {
        System.out.printf("%-10d %-20s %-20s %-15s %-15s%n",
                order.getOrderId(),
                order.getUserName(),
                order.getOrderDate().format(formatter),
                order.getTotalAmount(),
                order.getStatus());
    }

    System.out.println("=====================================================");
}
    // ================= ADD FOOD =================
private static void recordWaste() throws Exception {

    WasteRecord waste = new WasteRecord();

    int ingredientId = readInt("Enter Ingredient ID: ");

    BigDecimal quantity = readBigDecimal("Enter wasted quantity: ");

    System.out.print("Enter reason for waste: ");
    String reason = sc.nextLine();

    waste.setIngredientId(ingredientId);
    waste.setQuantity(quantity);
    waste.setReason(reason);

    if (wasteService.recordWaste(waste)) {
        System.out.println("Waste recorded successfully!");
        System.out.println("Ingredient stock deducted.");
    } else {
        System.out.println("Waste recording failed.");
    }
}

    private static void recordPurchase() throws Exception {

    Purchase purchase = new Purchase();

    int supplierId = readInt("Enter Supplier ID: ");
    int ingredientId = readInt("Enter Ingredient ID: ");

    BigDecimal quantity = readBigDecimal("Enter quantity purchased: ");
    BigDecimal cost = readBigDecimal("Enter total cost: ");

    purchase.setSupplierId(supplierId);
    purchase.setIngredientId(ingredientId);
    purchase.setQuantity(quantity);
    purchase.setTotalCost(cost);

    if (purchaseService.recordPurchase(purchase)) {
        System.out.println("Purchase recorded successfully!");
        System.out.println("Ingredient stock updated.");
    } else {
        System.out.println("Purchase failed.");
    }
}

private static void updateOrderStatus() {

    int orderId = readInt("Enter Order ID: ");

    System.out.println("\nSelect New Status:");
    System.out.println("1. PREPARING");
    System.out.println("2. COMPLETED");

    int choice = readInt("Enter choice: ");

    String status;

    switch (choice) {
        case 1 -> status = "PREPARING";
        case 2 -> status = "COMPLETED";
        default -> {
            System.out.println("Invalid status choice!");
            return;
        }
    }

    if (orderService.updateOrderStatus(orderId, status)) {
        System.out.println("Order status updated successfully!");
    } else {
        System.out.println(
            "Unable to update status. Check Order ID or current status."
        );
    }
}

    private static void addFood() throws Exception {

        FoodItem food = new FoodItem();

        System.out.print("Enter food name: ");
        food.setFoodName(sc.nextLine());

        System.out.print("Enter category: ");
        food.setCategory(sc.nextLine());

        BigDecimal price = readBigDecimal("Enter price: ");
        food.setPrice(price);

        System.out.print("Enter description: ");
        food.setDescription(sc.nextLine());

        food.setAvailable(true);

        if (foodService.addFood(food)) {
            System.out.println("Food item added successfully!");
        } else {
            System.out.println("Unable to add food item.");
        }
    }

    // ================= INVENTORY =================

    private static void viewInventory() throws Exception {

        List<Ingredient> ingredients =
                inventoryService.getInventory();

        System.out.println("\n---------- INVENTORY ----------");

        System.out.printf("%-10s %-20s %-12s %-10s%n",
                "ID", "Ingredient", "Quantity", "Unit");

        for (Ingredient ingredient : ingredients) {
            System.out.printf("%-10d %-20s %-12s %-10s%n",
                    ingredient.getIngredientId(),
                    ingredient.getIngredientName(),
                    ingredient.getQuantity(),
                    ingredient.getUnit());
        }
    }

    // ================= LOW STOCK =================

    private static void viewLowStock() throws Exception {

        List<Ingredient> ingredients =
                inventoryService.getLowStockItems();

        System.out.println("\n---------- LOW STOCK ALERT ----------");

        if (ingredients.isEmpty()) {
            System.out.println("All ingredients have sufficient stock.");
            return;
        }

        for (Ingredient ingredient : ingredients) {
            System.out.println(
                ingredient.getIngredientName()
                + " | Available: " + ingredient.getQuantity()
                + " " + ingredient.getUnit()
            );
        }
    }

    // ================= INPUT METHODS =================

    private static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static BigDecimal readBigDecimal(String message) {

        while (true) {
            try {
                System.out.print(message);
                BigDecimal value = new BigDecimal(sc.nextLine().trim());

                if (value.signum() < 0) {
                    System.out.println("Value cannot be negative.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
