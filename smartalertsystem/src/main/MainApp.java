
package main;

import service.AlertService;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlertService alertService = new AlertService();

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        alertService.checkAlert(userId);
    }
}