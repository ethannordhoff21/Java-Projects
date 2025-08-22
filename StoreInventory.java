// Main class to run the program
import java.util.Scanner;
public class StoreInventory {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nPet Store Inventory Management");
            System.out.println("1. Add a new item to the inventory");
            System.out.println("2. Display the current inventory");
            System.out.println("3. Update the quantity of an item");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    PetItem newItem = new PetItem(name, category, quantity, price);
                    inventory.addItem(newItem);
                    break;

                case 2:
                    inventory.displayInventory();
                    break;

                case 3:
                    System.out.print("Enter the name of the item to update: ");
                    String itemName = scanner.nextLine();
                    System.out.print("Enter the new quantity: ");
                    int newQuantity = scanner.nextInt();
                    inventory.updateItemQuantity(itemName, newQuantity);
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting the program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}