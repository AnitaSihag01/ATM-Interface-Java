package controller;

import operation.TransactionOperation;
import operation.UserOperation;
import org.postgresql.util.OSUtil;

import java.util.Scanner;

public class UserController {

    public void show() {
        try {
            int ch;
            UserOperation uo = new UserOperation();
            Scanner sc = new Scanner(System.in);
            do {
                System.out.println("Press 1 For Login");
                System.out.println("Press 2 For Forgot Password");
                System.out.println("Press 3 For Update Email");
                System.out.println("Press 4 For Exit");
                System.out.println("Enter Your Choice");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        uo.login();
                        break;
                    case 2:
                        uo.forgotPassword();
                        break;
                    case 3:
                        uo.updateEmail();
                        break;
                    case 4:
                        System.out.println("Exited");
                        break;
                    default:
                        System.out.println("Only Choose From Above Options");
                }
            } while (ch != 4);
        }catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
