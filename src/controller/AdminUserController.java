package controller;

import operation.AccountOperation;
import operation.AdminUserOperations;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminUserController {
    Scanner sc= new Scanner(System.in);
    int ch;
    AdminUserOperations adminuser= new AdminUserOperations();
    public void show() {
        try {
                System.out.println("Press 1 To Add New Customer");
                System.out.println("Press 2 To Delete Account");
                System.out.println("Press 3 To Show List Of All Customers");
                System.out.println("Press 4 For Exit");
                System.out.println("Enter Your Choice");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        adminuser.addCustomer();
                        break;
                    case 2:
                        AccountOperation accoperation = new AccountOperation();
                        accoperation.deleteAccount();
                        break;
                    case 3:
                        adminuser.listOfAllCustomers();
                        break;
                    case 4:
                        System.out.println("Exited Successfully !:)");
                        break;
                    default:
                        System.out.println("Only Choose From Above Options");

                }
        }catch (InputMismatchException in){
            System.out.println("Input Error :" + in.getMessage());
        }
    }
}
