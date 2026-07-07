package operation;

import bean.User;
import controller.TransactionController;
import dao.UserDao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserOperation {
    Scanner sc = new Scanner(System.in);
    User user = new User();
    UserDao userdao = new UserDao();
    public void login() {
        try {
            String email, password;
            System.out.println("Enter Your Email (with @gmail.com)");
            email = sc.next();
            System.out.println("Enter Your Password");
            password = sc.next();
            user.setEmail(email);
            user.setPassword(password);
            boolean b = userdao.login(email, password);
            if (b) {
                System.out.println("Welcome Customer :),Now You Can Perform Following Operations:");
                TransactionController trancontrol = new TransactionController();
                trancontrol.show();
            } else {
                System.out.println("Invalid Details,Try Again");
                login();
            }
        }catch (InputMismatchException io){
            System.out.println("Error: " + io.getMessage());
        }
    }

    public void forgotPassword() {
        try {
            String email;
            System.out.println("Enter Your Full Registered Email (with @email.com)");
            email=sc.next();

            // set to bean
            user.setEmail(email);

            // call UserDao class
            boolean b= userdao.validateEmail(email);
            if(b) {
                int ch ;
               String  password = userdao.forgotPassword(email);
                System.out.println("Your Password is : " + password);
                System.out.println("Press 1 If You Want To Login");
                System.out.println("Press  2 If You Want To  Update Your Password ");
                System.out.println("Enter Your Choice");
                ch=sc.nextInt();
                switch (ch){
                    case 1:
                        System.out.println("Now Proceed With Login");
                        login();
                        break;
                    case 2:
                        updatePassword(email);
                        break;
                    default:
                        System.out.println("Wrong Choice, BYYYYYY");

                }
            }
            else{
                System.out.println("This Email is not found,Try Again");
                forgotPassword();
            }
        }catch (InputMismatchException io){
            System.out.println("Error:" + io.getMessage());
        }
    }

    private void updatePassword(String email) {
        try {
            String newPassword;
            System.out.println("Enter Your New Password");
            newPassword = sc.next();
            user.setEmail(email);
            user.setPassword(newPassword);
            String updatedPassword = userdao.updatePassword(email, newPassword);
            System.out.println("Your New Updated Password is : " + updatedPassword);
            System.out.println("Now Don't Forgot This One");
        }catch (Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    }

    public void updateEmail() {
        String email;
        String newEmailId;
        System.out.println("Enter Your current Email (with @email.com)");
        email=sc.next();
        user.setEmail(email);
        boolean b=userdao.validateEmail(email);
        if(b){
            System.out.println("Validation Successfully,Now:");
            System.out.println("Enter New Email (with @email.com)");
            newEmailId=sc.next();
            user.setEmail(newEmailId);
            String updatedEmail =userdao.updateEmail(email,newEmailId);
            System.out.println("New Email is : " + updatedEmail);
        }
        else{
            System.out.println("Invalid Input");
        }
    }
}
