package operation;

import bean.Account;
import dao.AccountDao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AccountOperation {
    Scanner sc = new Scanner(System.in);

    public void createAccount(long userId) {
        try {
            long accID, accountNumber;
            double balance = 0;
            String accountType;
            System.out.println("Acccount Type : ");
            System.out.println("1. Saving Account");
            System.out.println("2. Current Account");
            System.out.println("Enter Your Choice");
            int ch = sc.nextInt();
            if (ch == 1) {
                accountType = "Saving Account";
            } else if (ch == 2) {
                accountType = "Current Account";
            } else {
                System.out.println("Select Only valid Choice");
                return;
            }
            long accNo = 1000000000L + (long) (Math.random() * 900000000);
            accountNumber = accNo;
            System.out.println("Balance : ");
            balance = sc.nextDouble();
            Account account = new Account();
            account.setAccountNumber(accountNumber);
            account.setAccountType(accountType);
            account.setBalance(balance);
            account.setUserId(userId);
            AccountDao accdao = new AccountDao();
            Account acc = accdao.createAccount(account);
            if (acc != null) {
                System.out.println("Account Created Successfully");
                System.out.println("Account ID: " + acc.getAccountId());
                System.out.println("User Id: " + acc.getUserId());
                System.out.println("Account Number: " + acc.getAccountNumber());
                System.out.println("Account Type:  " + acc.getAccountType());
                System.out.println("Balance : " + acc.getBalance());
            } else {
                System.out.println("Account not created");
            }
        }catch(InputMismatchException in){
            System.out.println("Error : "+ in.getMessage());
        }
    }
    public void deleteAccount(){
        long accId;
        System.out.println("Enter your Account Id");
        accId=sc.nextLong();
        Account acc= new Account();
        acc.setAccountId(accId);
        AccountDao accdao= new AccountDao();
       long cID= accdao.deleteAccount(accId);
        System.out.println("Account Deleted SuccessFully");
        System.out.println("Press 1 if You Want To Delete Customer as Well");
        System.out.println("Enter Your Choice");
        int ch=sc.nextInt();
        if(ch==1){
            AdminUserOperations aduser= new AdminUserOperations();
            aduser.deleteCustomer(cID);
        }

    }
}