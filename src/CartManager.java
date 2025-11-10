import java.util.Scanner;

public class CartManager {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create 3 fixed CartItem objects
        CartItem egg = new CartItem("Egg", 10, 0);
        CartItem milk = new CartItem("Milk", 20, 0);
        CartItem noodles = new CartItem("Noodles", 30, 0);

        // Store them in an array
        CartItem[] cart = { egg, milk, noodles };

        boolean running = true;

        while (running) {
            System.out.println("\n=== SHOPPING CART MENU ===");
            System.out.println("1. Add Egg");
            System.out.println("2. Add Milk");
            System.out.println("3. Add Noodles");
            System.out.println("4. View Cart");
            System.out.println("5. Increase Quantity");
            System.out.println("6. Decrease Quantity");
            System.out.println("7. Show Total Amount");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1 || choice == 2 || choice == 3) {
                CartItem item = cart[choice - 1];
                if (item.getQuantity() == 0) {
                    item.setQuantity(1);
                    System.out.println(item.getName() + " added to cart.");
                } else {
                    item.incrementQuantity();
                    System.out.println(item.getName() + " quantity increased.");
                }
            }

            else if (choice == 4) {
                System.out.println("\n--- Your Cart ---");
                boolean empty = true;
                for (CartItem item : cart) {
                    if (item.getQuantity() > 0) {
                        System.out.println(item);
                        empty = false;
                    }
                }
                if (empty) {
                    System.out.println("Cart is empty.");
                }
            }

            else if (choice == 5) {
                System.out.print("Enter item name to increase: ");
                String name = sc.next();
                for (CartItem item : cart) {
                    if (item.getName().equalsIgnoreCase(name)) {
                        item.incrementQuantity();
                        System.out.println("Increased quantity of " + name);
                    }
                }
            }

            else if (choice == 6) {
                System.out.print("Enter item name to decrease: ");
                String name = sc.next();
                for (CartItem item : cart) {
                    if (item.getName().equalsIgnoreCase(name)) {
                        item.decrementQuantity();
                        System.out.println("Decreased quantity of " + name);
                    }
                }
            }

            else if (choice == 7) {
                double total = 0;
                for (CartItem item : cart) {
                    total += item.getTotalPrice();
                }
                System.out.printf("Total Payable Amount: £%.2f%n", total);
            }

            else if (choice == 8) {
                System.out.println("Exiting... Thank you!");
                running = false;
            }

            else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
