import java.util.ArrayList;
import java.util.Scanner;
import java.util.*;
import WillPooleVendingMachine.*;

/**
 *
 * @author Will Poole
 */

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        VendingMachine vm = new VendingMachine();
        boolean running = true;

        while (running) {
            System.out.println("\n==== VENDING MACHINE ====");
            System.out.println("1. Show Items");
            System.out.println("2. Insert Coin");
            System.out.println("3. Select Item");
            System.out.println("4. Cancel Transaction");
            System.out.println("5. Exit");
            System.out.println("6. Check Change in Machine (FOR TESTING)");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    vm.showItems();
                    break;
                case "2":
                    System.out.print("Insert coin of values: PENNY, NICKEL, DIME, or QUARTER: ");
                    try {
                        Coin coin = Coin.valueOf(scanner.nextLine().toUpperCase());
                        vm.insertCoin(coin);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid input");
                    }
                    break;
                case "3":
                    System.out.print("Enter item name: ");
                    vm.selectItem(scanner.nextLine());
                    break;
                case "4":
                    vm.cancelTransaction();
                    break;
                case "5":
                    running = false;
                    break;
                case "6":
                    vm.showCoins();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
        System.out.println("Goodbye and thank you!");
    }
