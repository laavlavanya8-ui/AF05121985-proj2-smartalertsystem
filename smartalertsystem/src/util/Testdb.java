package util;

public class Testdb {
    public static void main(String[] args) {
        DBConnection.getConnection(); 

        System.out.println("1. Add Product");
        System.out.println("2. Exit");
        System.out.print("Choice: ");
    }
}