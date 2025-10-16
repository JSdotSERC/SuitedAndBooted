package classes;
import java.util.Scanner;

public class Procedures {
    private static final Scanner input = new Scanner(System.in);
    private static int addStockCounter = 0;
    private static final byte MAX_STOCK = 15;
    private static int orderCounter = 0;
    private static final byte MAX_ORDERS = 10;
    private static InventoryItem[] items = new InventoryItem[MAX_STOCK];
    private static Customer[] customers = new Customer[MAX_ORDERS];
    private static Order[] orders = new Order[MAX_ORDERS];
    private static final String divider = "============================================================"; //60 chars
    private static final String halfDivider = "=============================="; //30 chars
    private static final String[] categoryList =
            {"1. Jacket(M) - Men's Jackets", "2. Jacket(W) - Women's Jackets", "3. Suit(M) - Men's Suits",
                    "4. Suit(W) - Women's Suits", "5. Shirts - A shirt or blouse",
                    "6. Trousers(M) - Men's Trousers", "7. Trousers(W) - Women's Trousers",
                    "8. Skirt - Skirts", "9. Shoes(M) - Men's Shoes", "10. Shoes(W) - Women's Shoes", "11. Accessories - ties, scarves, etc."};
    private static int itemID = 1;
    private static int orderID = 1;


    //main menu procedures
    public static void displayOrders(){
        String header1 = "ID"; //4 chars
        String header2 = "Name"; //6 chars
        String header3 = "Item"; //6 chars
        String header4 = "Date"; //4 chars
        String header5 = "Status"; //6 chars
        System.out.println("==========");
        System.out.println("= ORDERS =");
        System.out.println("==========");
        System.out.printf("%-5s %-20s %-15s %-10s %-8s%n", header1, header2, header3, header4, header5);
        System.out.println(divider + "=====");
        if (orderCounter == 0){
            System.out.println("NO ORDERS");
        } else {
            for (int i = 0; i < orders.length; i++) {
                System.out.printf("%-5s %-20s %-15s %-10s %-8s%n", Order.getOrderID(),
                        Order.getName(), Order.getOrderItem(), Order.getOrderDate(), Order.getOrderStatus());
            }
        }
        System.out.println(divider + "=====");
        System.out.print("Enter \"M\" to return to the menu: ");
        String userChoice = input.nextLine();
        if(userChoice.toLowerCase().startsWith("m")) {
            Menu.showMainMenu();
        }
    }//to complete
    public static void markOrders(){
        System.out.println("=================");
        System.out.println("= ORDER MANAGER =");
        System.out.println("=================");
        if (orderCounter == 0){
            System.out.println("NO ORDERS\n");
            Menu.showMainMenu();
        }else {
            try {
                System.out.print("Please enter the ID of the order you wish to update: ");
                int updateOrderID = input.nextInt();
                input.nextLine();
                String previousStatus = orders[updateOrderID].getOrderStatus();
                String newStatus = "PENDING";
                System.out.println("Change status of order #" + updateOrderID + " from " + previousStatus + " to: ");
                System.out.println("1. COLLECTED");
                System.out.println("2. RETURNED");
                System.out.println("3. (Return to main menu)");
                System.out.print("Please enter select new status or return to menu (1-3): ");
                int menuSelection = input.nextInt();
                input.nextLine();
                switch(menuSelection){
                    case 1:
                        newStatus = "COLLECTED";
                        break;
                    case 2:
                        newStatus = "RETURNED";
                        break;
                    case 3:
                        System.out.println("\nOrder update cancelled.\n");
                        Menu.showMainMenu();
                        break;
                    default:
                        System.out.println("Invalid option! Please choose an option from 1 to 3.");
                    }
                orders[updateOrderID].setOrderStatus(newStatus);
                System.out.println("Status for order #" + updateOrderID + " has been changed from " + previousStatus +
                        " to " + newStatus + ".\n");
            }catch (Exception ex) {
                System.out.println("Invalid user input!");
            }
        }
        Menu.showMainMenu();
    }//to complete
    public static void displayCustomers(){
        String header1 = "Name"; //4 chars
        String header2 = "Student No."; //11 chars
        String header3 = "Address"; //7 chars
        String header4 = "Phone No."; //9 chars
        String header5 = "Email"; //5 chars
        System.out.println("=============");
        System.out.println("= CUSTOMERS =");
        System.out.println("=============");
        System.out.printf("%-15s %-15s %-25s %-12s %-10s%n", header1, header2, header3, header4, header5);
        System.out.println(divider + halfDivider);
        if (orderCounter == 0){
            System.out.println("NO CUSTOMERS");
        } else {
            for (int rowCount = 0; rowCount < customers.length; rowCount++) {
                System.out.printf("%-15s %-15s %-25s %-12s %-10s%n", Customer.getName(),
                        Customer.getStudentNumber(), Customer.getAddress(),
                        Customer.getPhoneNumber(), Customer.getEmail());
            }
        }
        System.out.println(divider + halfDivider);
        System.out.print("Enter \"M\" to return to the menu: ");
        String userChoice = input.nextLine();
        if(userChoice.toLowerCase().startsWith("m")) {
            Menu.showMainMenu();
        }
    }//to complete
    public static void displayStock(){
        String header1 = "ID"; // 2 chars
        String header2 = "Category"; //8 chars
        String header3 = "Item"; //4 chars
        String header4 = "Size"; //4 chars
        String header5 = "Stock"; //5 chars
        System.out.println("=============");
        System.out.println("= INVENTORY =");
        System.out.println("=============");
        System.out.printf("%-5s %-14s %-13s %-7s %-8s%n", header1, header2, header3, header4, header5);
        System.out.println(divider);
        if (addStockCounter == 0){
            System.out.println("NO INVENTORY");
        }else {
            //successfully displays object contents but only for the most recent, working on displaying all
            for (int rowCount = 0; rowCount < items.length; rowCount++) {
                /*System.out.printf("%-5s %-14s %-15s %-7s %-8s%n", InventoryItem.getItemID(), InventoryItem.getCategory(),
                        InventoryItem.getItemName(), InventoryItem.getSize(), InventoryItem.getStockLevel());*/
                System.out.printf("%-5s %-14s %-15s %-7s %-8s%n", items[rowCount].getItemID(), items[rowCount].getCategory(),
                        items[rowCount].getItemName(), items[rowCount].getSize(), items[rowCount].getStockLevel());

            }
            //tried a for-each loop to display contents of all objects in items array
            /*for (InventoryItem stockItem: items){
                System.out.printf("%-5s %-14s %-15s %-7s %-8s%n", InventoryItem.getItemID(), InventoryItem.getCategory(),
                        InventoryItem.getItemName(), InventoryItem.getSize(), InventoryItem.getStockLevel());
            }*/
        }
        System.out.println(divider);
        System.out.print("Enter \"M\" to return to the inventory manager: ");
        String userChoice = input.nextLine();
        if(userChoice.toLowerCase().startsWith("m")) {
            showInventoryManager();
        }

    }//to complete
    public static void exitSystem() {
        System.out.println("========");
        System.out.println("= EXIT =");
        System.out.println("========");
        System.out.print("Are you sure you want to exit? (Y/N): ");
        try {
            String userChoice = input.nextLine();
            if(userChoice.toLowerCase().startsWith("y")) {
                System.out.println("\nGoodbye!");
                System.exit(0);
            } else {
                Menu.showMainMenu();
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }//complete

    //other procedures
    public static void createNewOrder(){
        System.out.println("================");
        System.out.println("= CREATE ORDER =");
        System.out.println("================");
            if (orderCounter == MAX_ORDERS) {
                System.out.println("NO MORE ORDERS CAN BE MADE AT THIS TIME.\n");
                Menu.showMainMenu();
            }else if (addStockCounter == 0) {
                System.out.println("INVENTORY ITEMS ARE NEEDED TO CREATE AN ORDER.\n" +
                        "PLEASE USE THE INVENTORY MANAGER TO ADD ITEMS.\n ");
                Menu.showMainMenu();
            } else {
                try {
                    orderCounter++;
                    int newOrderID = orderID;
                    orderID++;
                    System.out.print("Enter customer name (enter \"exit\" to exit): ");
                    String customerName = input.nextLine();
                    if(customerName.toLowerCase().startsWith("e")) {
                        Menu.showMainMenu();
                    }
                    System.out.print("Enter customer Student No.: ");
                    String customerStuNum = input.nextLine();
                    System.out.print("Enter first line of customer address: ");
                    String customerAddress = input.nextLine();
                    System.out.print("Enter customer phone number: ");
                    String customerPhone = input.nextLine();
                    System.out.print("Enter customer email: ");
                    String customerEmail = input.nextLine();
                    customers[orderCounter] = new Customer(customerName, customerStuNum,
                            customerAddress, customerPhone, customerEmail);
                    System.out.printf("%-5s %-14s %-13s %-7s %-8s%n", "ID", "Category", "Item", "Size", "Stock");
                    System.out.println(divider);
                    for (int rowCount = 0; rowCount < items.length; rowCount++) {
                        System.out.printf("%-5s %-14s %-15s %-7s %-8s%n", InventoryItem.getItemID(), InventoryItem.getCategory(),
                                InventoryItem.getItemName(), InventoryItem.getSize(), InventoryItem.getStockLevel());
                    }
                    System.out.println(divider);
                    System.out.print("Please enter an item ID: ");
                    int orderItemID = input.nextInt();
                    input.nextLine();
                    String orderItem = items[orderItemID].getItemName();
                    //items[orderItemID].setStockLevel(); // subtract 1 from current stock level
                    System.out.print("Enter order date (DD/MM/YY): ");
                    String prepDate = input.nextLine();
                    String status = "PENDING";
                    String statusDate = "-";
                    orders[orderCounter] = new Order(customerName, customerStuNum,
                            customerAddress, customerPhone, customerEmail,
                            newOrderID, orderItem, prepDate, status, statusDate);
                    System.out.println("\nCustomer and order saved!\n");
                    System.out.print("Would you like to create another order? (Y/N): ");
                    String userChoice = input.nextLine();
                    if(userChoice.toLowerCase().startsWith("y")) {
                       createNewOrder();
                    } else {
                        Menu.showMainMenu();
                    }
                } catch (Exception ex) {
                    System.out.println("Invalid user input!");
                }
            }
    }
    public static void getNewInventory(){
        if (addStockCounter == MAX_STOCK){
            System.out.println("MAXIMUM INVENTORY ITEMS ADDED.\n");
            showInventoryManager();
        } else {
            System.out.println("ITEM CATEGORIES");
            System.out.println("---------------");
            for (int i = 0; i < categoryList.length; i++) {
                System.out.println(categoryList[i]);
            }
            System.out.println("---------------");
            try {
                int inventoryID = itemID;
                itemID++;
                String itemCategory = "-";
                System.out.print("Please select an item category (enter 1-11): ");
                int catMenuChoice = input.nextInt();
                input.nextLine();
                switch (catMenuChoice){
                    case 1:
                        itemCategory = "JACKET(M)";
                        break;
                    case 2:
                        itemCategory = "JACKET(W)";
                        break;
                    case 3:
                        itemCategory = "SUIT(M)";
                        break;
                    case 4:
                        itemCategory = "SUIT(W)";
                        break;
                    case 5:
                        itemCategory = "SHIRTS";
                        break;
                    case 6:
                        itemCategory = "TROUSERS(M)";
                        break;
                    case 7:
                        itemCategory = "TROUSERS(W)";
                        break;
                    case 8:
                        itemCategory = "SKIRT";
                        break;
                    case 9:
                        itemCategory = "SHOES(M)";
                        break;
                    case 10:
                        itemCategory = "SHOES(W)";
                        break;
                    case 11:
                        itemCategory = "ACCESSORIES";
                        break;
                    default:
                        System.out.println("Invalid option! Please choose an option from 1 to 11.");
                        createNewOrder();
                }
                System.out.print("Enter item name: ");
                String itemName = input.nextLine();
                System.out.println("SIZE LIST");
                System.out.println("---------------");
                System.out.println("1. S\n2. M\n3. L");
                System.out.println("---------------");
                char itemSize = '-';
                System.out.print("Select size (enter 1-3): ");
                int sizeMenuChoice = input.nextInt();
                input.nextLine();
                switch (sizeMenuChoice){
                    case 1:
                        itemSize = 'S';
                        break;
                    case 2:
                        itemSize = 'M';
                        break;
                    case 3:
                        itemSize = 'L';
                        break;
                    default:
                        System.out.println("Invalid option! Please choose an option from 1 to 3.");
                }
                System.out.print("Set item stock level: ");
                int itemStock = input.nextInt();
                input.nextLine();
                items[itemID] = new InventoryItem(inventoryID, itemCategory, itemName, itemSize, itemStock);
                addStockCounter++;
                System.out.println("\nItem successfully added!\n");
                System.out.print("Would you like to add another item? (Y/N): ");
                String repeatCheck = input.nextLine();
                if(repeatCheck.toLowerCase().startsWith("y")) {
                    getNewInventory();
                } else {
                    showInventoryManager();
                }
            } catch (Exception ex) {
                System.out.println("Invalid user input!");
            }
        }
    }
    public static void editInventory(){
        if (addStockCounter == 0){
            System.out.println("NO INVENTORY\n");
            showInventoryManager();
        }else {
            try{
                System.out.println("Please enter the ID of the item you wish to update: ");
                int editItemID = input.nextInt();
                input.nextLine();
                String previousCat = items[editItemID].getCategory();
                System.out.println("ITEM CATEGORIES");
                System.out.println("---------------");
                for (int i = 0; i < categoryList.length; i++) {
                    System.out.println(categoryList[i]);
                }
                System.out.println("---------------");
                String itemCategory = "-";
                System.out.print("Please select an item category (enter 1-11): "); // now read as invalid input by the try-catch, was working
                int catMenuChoice = input.nextInt();
                input.nextLine();
                switch (catMenuChoice) {
                    case 1:
                        itemCategory = "JACKET(M)";
                        break;
                    case 2:
                        itemCategory = "JACKET(W)";
                        break;
                    case 3:
                        itemCategory = "SUIT(M)";
                        break;
                    case 4:
                        itemCategory = "SUIT(W)";
                        break;
                    case 5:
                        itemCategory = "SHIRTS";
                        break;
                    case 6:
                        itemCategory = "TROUSERS(M)";
                        break;
                    case 7:
                        itemCategory = "TROUSERS(W)";
                        break;
                    case 8:
                        itemCategory = "SKIRT";
                        break;
                    case 9:
                        itemCategory = "SHOES(M)";
                        break;
                    case 10:
                        itemCategory = "SHOES(W)";
                        break;
                    case 11:
                        itemCategory = "ACCESSORIES";
                        break;
                    default:
                        System.out.println("Invalid option! Please choose an option from 1 to 11.");
                }
                items[editItemID].setCategory(itemCategory);
                String newCat =  items[editItemID].getCategory();
                System.out.println("Item category for item #" + editItemID + " has been changed from " + previousCat +
                        " to " + newCat + ".\n");
            }catch (Exception ex) {
                System.out.println("Invalid user input!");
            }
            showInventoryManager();
        }
    } // switch statement no longer working, to fix
    public static void showInventoryManager(){
        System.out.println("=====================");
        System.out.println("= INVENTORY MANAGER =");
        System.out.println("=====================");
        System.out.println("1. Display current inventory");
        System.out.println("2. Add new inventory item");
        System.out.println("3. Edit item category");
        System.out.println("4. Return to main menu");
        System.out.print("Please choose an option (1-4): ");
        try {
            int menuSelection = input.nextInt();
            input.nextLine();
            switch(menuSelection){
                case 1:
                    displayStock();
                    break;
                case 2:
                    getNewInventory();
                    break;
                case 3:
                    editInventory();
                    break;
                case 4:
                    Menu.showMainMenu();
                    break;
                default:
                    System.out.println("Invalid option! Please choose an option from 1 to 3.");
                    showInventoryManager();
            }
        }catch (Exception ex) {
            System.out.println("Invalid user input!");
        }
    }

}
