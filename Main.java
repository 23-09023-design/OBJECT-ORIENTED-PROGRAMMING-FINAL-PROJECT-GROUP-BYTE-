import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Product> menu = createMenu();

    // --------------------------------------------------------
    // 9.1 PRODUCT MENU DATABASE
    // --------------------------------------------------------

    private static List<Product> createMenu() {
        List<Product> products = new ArrayList<>();

        // PREMIUM BURGERS
        products.add(new Burger(1, "Bigz Burger", 198,
                "Premium signature burger"));

        products.add(new Burger(2, "Cheesy Pounder", 138,
                "Cheesy beef burger"));

        products.add(new Burger(3, "Nashville Chicken Sandwich", 188,
                "Crispy Nashville chicken"));

        products.add(new Burger(4, "Sweet Onion Barbecue", 138,
                "Sweet onion barbecue burger"));

        products.add(new Burger(5, "Bacon Mushroom Melt", 158,
                "Bacon and mushroom burger"));

        products.add(new Burger(6, "VLT Burger", 138,
                "Vegetable, lettuce and tomato burger"));

        products.add(new Burger(7, "Triple Cheese Burger", 158,
                "Triple cheese burger"));

        products.add(new Burger(8, "Quarter Pounder", 128,
                "Quarter-pound beef burger"));

        products.add(new Burger(9, "Honey Mustard Crispy Chicken", 148,
                "Crispy chicken with honey mustard"));

        products.add(new Burger(10, "Hungarian Sausage", 88,
                "Hungarian sausage sandwich"));

        products.add(new Burger(11, "Double Bigz Burger", 228,
                "Double patty signature burger"));

        // SIDES
        products.add(new SideItem(12, "Flavored Fries", 88,
                "Seasoned flavored fries"));

        products.add(new SideItem(13, "Upgrade Fries", 65,
                "Upgrade to fries"));

        // DRINKS
        products.add(new Beverage(14, "Detox Calamansi", 78,
                "7-Brew drink"));

        products.add(new Beverage(15, "Strawberry Fizz", 88,
                "7-Brew drink"));

        products.add(new Beverage(16, "Strawberry Kiwi Mix", 88,
                "7-Brew drink"));

        products.add(new Beverage(17, "Soda", 15,
                "Bottled soda"));

        products.add(new Beverage(18, "Water Bottle", 10,
                "Bottled water"));

        return Collections.unmodifiableList(products);
    }

    // --------------------------------------------------------
    // 9.2 EMPLOYEE LOGIN
    // --------------------------------------------------------

    private static String login() {

        System.out.println("\n====================================");
        System.out.println("          BIGZ BURGER POS           ");
        System.out.println("====================================");

        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.print("Employee ID: ");
            String id = sc.nextLine().trim();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (id.equalsIgnoreCase("EMP01")
                    && password.equals("byte")) {

                System.out.println(
                    "\nLogin successful. Welcome, " + id + "!"
                );

                return id;
            }

            System.out.println(
                "Invalid login. Attempts left: " + (3 - attempt)
            );
        }

        return null;
    }

    // --------------------------------------------------------
    // 9.3 INPUT VALIDATION
    // --------------------------------------------------------

    private static int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private static double readMoney(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
            }

            System.out.println("Enter a valid amount.");
        }
    }

    // --------------------------------------------------------
    // 9.4 DISPLAY MENU BY CATEGORY
    // --------------------------------------------------------

    private static void displayCategory(String category) {

        System.out.println(
            "\n================ " + category.toUpperCase()
            + " ================"
        );

        System.out.printf(
            "%-4s %-39s %12s%n",
            "ID", "MENU ITEM", "PRICE"
        );

        System.out.println(
            "-----------------------------------------------------------"
        );

        for (Product p : menu) {

            if (p.getCategory().equals(category)) {

                System.out.printf(
                    "%-4d %-39s PHP %7.2f%n",
                    p.getId(), p.getName(), p.getPrice()
                );
            }
        }

        System.out.println(
            "-----------------------------------------------------------"
        );
    }

    private static Product findProduct(int id) {

        for (Product p : menu) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // --------------------------------------------------------
    // 9.5 ADD ORDER
    // --------------------------------------------------------

    private static void addOrder(Order order) {

        while (true) {

            System.out.println("\n============== ADD ORDER ==============");
            System.out.println("1. Premium Burgers");
            System.out.println("2. Sides");
            System.out.println("3. Drinks");
            System.out.println("4. View Current Order");
            System.out.println("5. Remove Item from Current Order");
            System.out.println("0. Finish Adding Order");
            System.out.println("========================================");

            int choice = readInt("Select option: ");

            if (choice == 0) {
                return;
            }

            if (choice == 4) {
                order.display();
                continue;
            }

            if (choice == 5) {
                removeOrderItem(order);
                continue;
            }

            String category;

            if (choice == 1) {
                category = "Burgers";
            } else if (choice == 2) {
                category = "Sides";
            } else if (choice == 3) {
                category = "Drinks";
            } else {
                System.out.println("Invalid option.");
                continue;
            }

            displayCategory(category);

            int id = readInt("Enter Product ID (0 to go back): ");

            if (id == 0) {
                continue;
            }

            Product selected = findProduct(id);

            if (selected == null
                    || !selected.getCategory().equals(category)) {

                System.out.println(
                    "Invalid product ID for this category."
                );

                continue;
            }

            int quantity = readInt("Enter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }

            System.out.print(
                "Customization / special request (Enter if none): "
            );

            String customization = sc.nextLine().trim();

            order.addItem(
                new OrderItem(selected, quantity, customization)
            );

            System.out.println(
                "Added: " + quantity + " x " + selected.getName()
            );

            System.out.printf(
                "Current order total: PHP %.2f%n",
                order.calculateTotal()
            );
        }
    }

    // --------------------------------------------------------
    // 9.6 REMOVE ORDER ITEM
    // --------------------------------------------------------

    private static void removeOrderItem(Order order) {

        if (order.isEmpty()) {
            System.out.println("There are no items to remove.");
            return;
        }

        order.display();

        int number = readInt(
            "Enter item number to remove (0 to cancel): "
        );

        if (number == 0) {
            return;
        }

        if (order.removeItem(number - 1)) {
            System.out.println("Item removed successfully.");
        } else {
            System.out.println("Invalid item number.");
        }
    }

    // --------------------------------------------------------
    // 9.7 CHECKOUT AND DISCOUNT
    // --------------------------------------------------------

    private static boolean checkout(Order order, String employeeId) {

        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            return false;
        }

        order.display();

        double subtotal = order.calculateTotal();

        System.out.println("\nDISCOUNT");
        System.out.println("0. No Discount");
        System.out.println("1. PWD (20%)");
        System.out.println("2. Senior Citizen (20%)");

        int discountChoice;

        do {
            discountChoice = readInt("Select discount: ");

            if (discountChoice < 0 || discountChoice > 2) {
                System.out.println("Choose 0, 1, or 2.");
            }

        } while (discountChoice < 0 || discountChoice > 2);

        String discountType = "None";
        double discount = 0;

        if (discountChoice == 1) {
            discountType = "PWD";
            discount = subtotal * 0.20;
        }

        if (discountChoice == 2) {
            discountType = "Senior Citizen";
            discount = subtotal * 0.20;
        }

        if (discountChoice != 0) {
            System.out.println(
                "Please present a valid " + discountType + " ID."
            );
        }

        double due = subtotal - discount;

        System.out.printf(
            "Subtotal: PHP %.2f%nDiscount: PHP %.2f%nAMOUNT DUE: PHP %.2f%n",
            subtotal, discount, due
        );

        // PAYMENT OPTIONS
        System.out.println("\nMODE OF PAYMENT");
        System.out.println("1. Cash");
        System.out.println("2. GCash");
        System.out.println("3. Card");

        int method;

        do {
            method = readInt("Select payment method: ");

            if (method < 1 || method > 3) {
                System.out.println("Choose 1, 2, or 3.");
            }

        } while (method < 1 || method > 3);

        // POLYMORPHISM: Payment reference accepts different child objects.
        Payment payment;

        if (method == 1) {

            payment = new CashPayment(
                due,
                readMoney("Cash received: PHP ")
            );

        } else if (method == 2) {

            System.out.print("GCash reference number: ");

            payment = new GCashPayment(
                due, sc.nextLine()
            );

        } else {

            System.out.println("1. Debit Card");
            System.out.println("2. Credit Card");

            int card;

            do {
                card = readInt("Select card type: ");
            } while (card != 1 && card != 2);

            payment = new CardPayment(
                due,
                card == 1 ? "Debit" : "Credit"
            );
        }

        if (!payment.processPayment()) {

            if (payment instanceof CashPayment) {

                CashPayment cash = (CashPayment) payment;

                System.out.printf(
                    "Insufficient cash. Remaining balance: PHP %.2f%n",
                    due - cash.getCashReceived()
                );

            } else {
                System.out.println(
                    "Payment details are incomplete or invalid."
                );
            }

            System.out.println(
                "Checkout was not completed. Your order is still saved."
            );

            return false;
        }

        Receipt receipt = new Receipt(
            order, payment, discountType,
            discount, due, employeeId
        );

        System.out.println(receipt.print());

        SalesRecord.save(receipt);

        return true;
    }

    // --------------------------------------------------------
    // 9.8 MAIN MENU AND PROGRAM EXECUTION
    // --------------------------------------------------------

    public static void main(String[] args) {

        String employeeId = login();

        if (employeeId == null) {
            System.out.println("Access denied.");
            return;
        }

        Order order = new Order();

        while (true) {

            System.out.println("\n=============== MAIN MENU ===============");
            System.out.println("1. Add Order");
            System.out.println("2. View Order");
            System.out.println("3. Delete Item");
            System.out.println("4. Checkout");
            System.out.println("5. Daily Sales");
            System.out.println("6. Clear Order");
            System.out.println("0. Exit");
            System.out.println("==========================================");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addOrder(order);
                    break;

                case 2:
                    order.display();
                    break;

                case 3:
                    removeOrderItem(order);
                    break;

                case 4:
                    if (checkout(order, employeeId)) {
                        order.clear();
                    }
                    break;

                case 5:
                    SalesRecord.showToday();
                    break;

                case 6:
                    if (order.isEmpty()) {
                        System.out.println("Your order is already empty.");
                    } else {
                        order.clear();
                        System.out.println("Order cleared.");
                    }
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using Bigz Burger POS. Goodbye!"
                    );

                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
