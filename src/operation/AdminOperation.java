package operation;

import bean.Admin;
import controller.AdminUserController;
import dao.AdminDao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminOperation {
    long aID;
    String adName, email,password;
    Scanner sc= new Scanner(System.in);
    AdminDao adao=new AdminDao();

    public void login() {
        try {
            System.out.println("Enter your admin id and password for login respectively");
            aID = sc.nextLong();
            password = sc.next();
            Admin admin = new Admin();
            admin.setId(aID);
            admin.setPassword(password);
            boolean b;
            b = adao.login(aID, password);
            if (b) {
                System.out.println("Press 1 to Register New Admin");
                System.out.println("Press 2 Perform On Costumer");
                int ch;
                System.out.println("Enter Your Choice");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        newRegister();
                        break;
                    case 2:
                        AdminUserController adminusercontroller = new AdminUserController();
                        adminusercontroller.show();
                        break;
                    default:
                        System.out.println("No Choice Except Above 2");
                }

            }
        }catch(InputMismatchException io){
            System.out.println("Error : " + io.getMessage());
        }

    }

    public void deleteAdmin() {
        try {
            System.out.println("Enter Your Registered Email And Password To Delete");
            email = sc.next();
            password = sc.next();
            Admin admin = new Admin();
            adao.deleteAdmin(email,password);
        }catch(InputMismatchException e){
            System.out.println("Input Error : " + e.getMessage());
        }
    }


    public void forgotPassword() {
        try {
            System.out.println("Enter Your Registered mail id");
            email = sc.next();
            Admin admin = new Admin();
            admin.setEmail(email);
            boolean b;
            b = adao.verification(email);
            if (b) {
                    System.out.println("OTP Sent Successfully");
                    int otp = (int) (Math.random() * 9000) + 1000;
                    System.out.println("Your OTP is: " + otp);
                    System.out.println("Enter Your OTP");
                    int userOtp = sc.nextInt();
                        if (userOtp == otp) {
                            String password;
                            password=adao.forgotPassword(email);
                            System.out.println("Your Password is : " + password);
                            System.out.println("Do You Want To Update Your Password ? ");
                            System.out.println("1. YES");
                            System.out.println("2. NO");
                            System.out.println("Enter Your Choice");
                            int ch=sc.nextInt();
                            if(ch==1){
                                System.out.println("Enter Your Email");
                                email=sc.next();
                                System.out.println("Enter Your New Password");
                                String newPassword=sc.next();
                                Admin ad= new Admin();
                                ad.setEmail(email);
                                ad.setPassword(newPassword);
                                adao.updatePassword(email,newPassword);

                            }
                        } else {
                            System.out.println("Wrong OTP");
                        }

            }
        }catch (InputMismatchException io){
            System.out.println("Error : " + io.getMessage());
        }
    }

    private void updatePassword() {
        try {
            System.out.println("Enter Your Email");
            email=sc.next();
            System.out.println("Enter Your New Password");
            String newPassword = sc.next();
            Admin admin = new Admin();
           adao.updatePassword(email,newPassword);
        }catch(InputMismatchException io){
            System.out.println("Input Error : " + io.getMessage());
        }
    }

    public void newRegister() {
        try {
            System.out.println("Enter Admin Name");
            adName = sc.next();
            System.out.println("Enter Admin Email (without @gmail.com)");
            email = sc.next();
            String emailUser = this.email + "@gmail.com";
            System.out.println("Enter Admin Password");
            password=sc.next();
            Admin admin=new Admin();
            admin.setName(adName);
            admin.setEmail(emailUser);
            admin.setPassword(password);
            boolean success = adao.newRegister(admin);

            if (success) {
                System.out.println("Congratulations! Admin Registered Successfully|:)");
                System.out.println("Your Admin ID is: " + admin.getId()); // ID set by DB
                System.out.println("Enter 'Yes' If You Want To Login Now:");
                String x = sc.nextLine();
                if (x.equalsIgnoreCase("Yes")) {
                    login();
                } else {
                    System.out.println("You can login later from the main menu.");
                }
            } else {
                System.out.println("Registration failed. Email may already exist.");
            }
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public void updateEmail() {
        System.out.println("Enter Your Current Email Id");
        email=sc.next();
        System.out.println("Enter Your Password");
        password=sc.next();
        Admin ad= new Admin();
        ad.setEmail(email);
        ad.setPassword(password);
        boolean b;
        b=adao.validationCheckForEmailUpdate(email,password);
        if(b){
            System.out.println("Validation Successful,Now Proceed Further");
            System.out.println("Enter Your Password");
            password=sc.next();
            System.out.println("Enter Your New Email ID with @gmail.com");
            String newEmailID= sc.next();
            Admin admin= new Admin();
            admin.setEmail(newEmailID);
            adao.updateEmail(email,newEmailID,password);

        }
    }
}
