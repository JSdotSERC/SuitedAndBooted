package classes;

public class Order extends Customer {
    public static int orderID;
    private static String orderItem = "";
    private static String orderDate = "";
    private static String orderStatus = "";
    private static String statusDate = "";

    public void setOrderID(){
        this.orderID = orderID;
    }
    public static int getOrderID(){
        return orderID;
    }
    public void setOrderItem(){
        this.orderItem = orderItem;
    }
    public static String getOrderItem(){
        return orderItem;
    }
    public void setOrderDate(){
        this.orderDate = orderDate;
    }
    public static String getOrderDate(){
        return orderDate;
    }
    public void setOrderStatus(String newStatus){
        this.orderStatus = orderStatus;
    }
    public static String getOrderStatus(){
        return orderStatus;
    }
    public void setStatusDate(){
        this.statusDate = statusDate;
    }
    public static String getStatusDate(){
        return statusDate;
    }

    public Order(){
        super();
        orderID = 0;
        orderItem = "";
        orderDate = "";
        orderStatus = "";
        statusDate = "";
    }
    public Order(String name, String studentNumber, String address, String phoneNumber, String email,
                 int orderID,String orderItem, String orderDate, String orderStatus, String statusDate){
        super(name, studentNumber, address, phoneNumber, email);
        this.orderID = orderID;
        this.orderItem = orderItem;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
        this.statusDate = statusDate;
    }
}
