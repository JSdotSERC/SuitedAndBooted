package classes;

public class Customer {
    private static String name = "";
    private static String studentNumber = "";
    private static String address = "";
    private static String phoneNumber = "";
    private static String email = "";
    private String orderStatus = "";

    public void setName(){
        this.name = name;
    }
    public static String getName(){
        return name;
    }
    public void setStudentNumber(){
        this.studentNumber = studentNumber;
    }
    public static String getStudentNumber(){
        return studentNumber;
    }
    public void setAddress(){
        this.address = address;
    }
    public static String getAddress(){
        return address;
    }
    public void setPhoneNumber(){
        this.phoneNumber = phoneNumber;
    }
    public static String getPhoneNumber(){
        return phoneNumber;
    }
    public void setEmail(){
        this.email = email;
    }
    public static String getEmail(){
        return email;
    }

    public Customer(){
        name = "";
        studentNumber = "";
        address = "";
        phoneNumber = "";
        email = "";
    }
    public Customer (String name, String studentNumber, String address,
                     String phoneNumber, String email){
        this.name = name;
        this.studentNumber = studentNumber;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}
