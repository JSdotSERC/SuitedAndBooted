package classes;

public class InventoryItem {

    //attributes
    private static int itemID;
    private static String category;
    private static String itemName;
    private static char size;
    private static int stockLevel;

    //getters
    public static int getItemID(){
        return itemID;
    }
    public static String getCategory(){return category;}

    public static String getItemName(){return itemName;}

    public static char getSize(){return size;}

    public static int getStockLevel(){return stockLevel;}

    //setters
    public void setCategory(String category){ this.category = category;}
    public void setItemName(String itemName){this.itemName = itemName;}
    public void setSize(char size){
        this.size = size;
    }
    public void setStockLevel(int stockLevel){
        this.stockLevel = stockLevel;
    }

    //parameterised constructor
    public InventoryItem(int itemID, String category, String itemName, char size, int stockLevel){
        this.itemID = itemID;
        this.category = category;
        this.itemName = itemName;
        this.size = size;
        this.stockLevel = stockLevel;
    }
    @Override
    public String toString(){
        /*return itemID + "     " + category + "              " + itemName + "             " +
                size + "       " + stockLevel + "        ";
        return Integer.toString(itemID) + category + itemName +
        Character.toString(size) + Integer.toString(stockLevel);*/
        return (System.out.printf("%-5s %-14s %-13s %-7s %-8s%n", itemID, category,
                itemName, size, stockLevel)).toString();
    }
}
