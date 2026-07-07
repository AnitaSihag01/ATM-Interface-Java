package controller;


import operation.AdminOperation;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminController {
    Scanner sc= new Scanner(System.in);
    int ch;
    AdminOperation ao= new AdminOperation();
    public void show() {
        try {
            do {
                System.out.println("Press 1 For Login if already Registered");
                System.out.println("Press 2 For delete Existing Admin");
                System.out.println("Press 3 For Forgot Password");
                System.out.println("Press 4 For Update Email Id");
                System.out.println("Enter Your Choice");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        ao.login();
                        break;
                    case 2:
                        ao.deleteAdmin();
                        break;
                    case 3:
                        ao.forgotPassword();
                        break;
                    case 4:
                        ao.updateEmail();
                        break;
                    default:
                        System.out.println("Only Enter The Choices Give Above");

                }
            }while(ch!=0);
        }catch (InputMismatchException io){
            System.out.println("Error :" + io.getMessage());
        }
    }
}
