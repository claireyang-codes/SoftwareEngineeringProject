import java.util.ArrayList;
import java.util.Scanner;

/**
 * Provides the main entry point for the courier management system.
 * Creates the system components and allows the user to navigate between the receiving, placement, and display systems.
 */
public class Main {
    /**
     * Starts the courier management system and displays the main menu.
     * Allows the user to select a system or exit the program.
     * @param args command-line arguments supplied when the program starts
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //objects of each class
        ReceivingSystem receiving = new ReceivingSystem();
        PlacementSystem placement = new PlacementSystem(receiving);
        DisplaySystem display = new DisplaySystem(receiving, placement);
        int choice = -1;
        while (choice != 0) {
            System.out.println("Welcome to the Courier Management System");
            System.out.println("1. Receiving System");
            System.out.println("2. Placement System");
            System.out.println("3. Display System");
            System.out.println("0. Exit");
            System.out.println("Select a system:");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                receiving.runMenu(scanner);

                display.setWarehouses(receiving.getWarehouses());
                display.setBoxTypes();
            }
            else if (choice == 2) {
                placement.placeBoxes();
            }
            else if (choice == 3) {
                display.start();
            }
            else if (choice == 0) {
                System.out.println("Thank you for using the Courier Management System!");
            }
            else {
                System.out.println("Invalid, please try again");
            }
        }
        scanner.close();
    }
}