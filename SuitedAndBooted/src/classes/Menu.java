package classes;
import java.util.Scanner;

public class Menu {
    private static final Scanner input = new Scanner(System.in);

    public static void showMainMenu(){
        System.out.println("=====================");
        System.out.println("= SUITED AND BOOTED =");
        System.out.println("=====================");
        System.out.println("=     MAIN MENU     =");
        System.out.println("=====================\n");
        System.out.println("1. Create Order");
        System.out.println("2. View orders");
        System.out.println("3. Collect/Return Orders");
        System.out.println("4. View current customers");
        System.out.println("5. Inventory Manager");
        System.out.println("6. Exit system\n");
        System.out.print("Please choose an option (1-6): ");
        try{
            int menuSelection = input.nextInt();
            input.nextLine();
            switch(menuSelection){
                case 1:
                    Procedures.createNewOrder();
                    break;
                case 2:
                    Procedures.displayOrders();
                    break;
                case 3:
                    Procedures.markOrders();
                    break;
                case 4:
                    Procedures.displayCustomers();
                    break;
                case 5:
                    Procedures.showInventoryManager();
                    break;
                case 6:
                    Procedures.exitSystem();
                    break;
                default:
                    System.out.println("Invalid option! Please choose an option from 1 to 6.");
                    showMainMenu();
            }
        }catch (Exception ex){
            System.out.println("Invalid user input!");
        }
    }

}
