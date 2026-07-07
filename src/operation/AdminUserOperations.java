package operation;

import bean.User;
import dao.AdminUserDao;

import java.util.Scanner;

public class AdminUserOperations {
    long uID;
    String name,password,email,address,phoneNo;
    Scanner sc= new Scanner(System.in);
    AdminUserDao userdao= new AdminUserDao();
    public void addCustomer() {
        try {
            System.out.println("Enter The Following Details");
            System.out.println("Name :");
            name = sc.next();
            System.out.println("Email ID (without @gmail.com)");
            email = sc.next();
            String newEmail= this.email + "@gmail.com";
            System.out.println("Password :");
            password = sc.next();
            System.out.println("Address : ");
            address = sc.next();
            System.out.println("Phone Number : ");
            phoneNo = sc.next();
            if(phoneNo.length() != 10){
                System.out.println("Phone Number must be exactly 10 digits");
                return;
            }
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            user.setAddress(address);
            user.setPhone(phoneNo);
            boolean success = userdao.addCustomer(user);

            if (success) {
                System.out.println("Congratulations! Customer Registered Successfully|:)");
                System.out.println("Your Customer ID is: " + user.getUserId());
                long userId= user.getUserId();
                System.out.println(userId);
                System.out.println(" Now,Create Customer's Account");
                AccountOperation ao= new AccountOperation();
                ao.createAccount(userId);
            }
            else {
                System.out.println("Error,try Again");
                addCustomer();
            }
        }catch (Exception e){
            System.out.println("Error : " + e.getMessage());
        }

    }

    public void deleteCustomer(long cID) {
        boolean success=userdao.deleteCustomer(cID);
        if(success){
            System.out.println("Customer Deleted SuccessFully");
        }
        else{
            System.out.println("Something went Wrong,Try Again");
            deleteCustomer(cID);
        }
    }

    public void listOfAllCustomers() {
        System.out.println("HERE IS THE LIST OF ALL REGISTERED USERS : ");
        AdminUserDao adminuser= new AdminUserDao();
        adminuser.listOfAllCustomers();
    }
}
