package start;

import controller.AdminController;
import controller.UserController;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EntryPoint {
    Scanner sc = new Scanner(System.in);
    int ch;
    AdminController ac = new AdminController();
    UserController uc = new UserController();
     public void show() {
             try {
                 System.out.println("Press 1 For Admin");
                 System.out.println("Press 2 For User");
                 System.out.println("Enter Your Choice ");
                 ch = sc.nextInt();
                 switch (ch) {
                     case 1:
                         ac.show();
                         break;
                     case 2:

                         uc.show();
                         break;
                     default:
                         System.out.println("Only Enter Above Give Choice,Try Again :)");
                 }
             }catch (InputMismatchException io){
                 System.out.println("Wrong Input");
             }
}
}