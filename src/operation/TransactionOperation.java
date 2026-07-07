package operation;

import bean.*;
import dao.TransactionDao;

import java.util.Scanner;

public class TransactionOperation {
    Transaction trans= new Transaction();
Scanner sc= new Scanner(System.in);
TransactionDao transdao= new TransactionDao();
    public void checkBalance() {
        try {
           User user = new User();
            long cID;
            System.out.println("Enter Your Customer Id To Check Balance");
            cID = sc.nextLong();
            user.setUserId(cID);
            double balance = transdao.checkBalance(cID);
            System.out.println("Your Current Total Balance is: " + balance);
        }catch (Exception e){
            System.out.println("No Transaction Is Made By This User");
            checkBalance();
        }
    }
    public void depositMoney() {

        long deposit, accID;
        TransactionStatus status;

        System.out.println("Enter Your Account ID");
        accID = sc.nextLong();

        System.out.println("Enter The Amount To Deposit");
        deposit = sc.nextLong();

        if(deposit <= 0){
            System.out.println("Invalid Amount");
            return;
        }

        status = transdao.deposit(accID, deposit);

        if (status == TransactionStatus.SUCCESS) {

            System.out.println("Deposit Successful");

            TransactionType type = TransactionType.DEPOSIT;

            boolean b = transdao.saveTransaction(accID, deposit, type, status);

            if (b) {
                System.out.println("Press 1 If You Want To Check Your Total Balance");
                int ch = sc.nextInt();

                if (ch == 1) {
                    checkBalance();
                } else {
                    System.out.println("Have A Nice Day :)");
                }

            } else {
                System.out.println("Transaction could not be recorded.");
            }

        } else {
            System.out.println("Deposit Failed");
        }
    }
    public void withdrawMoney() {
    }
    public void transferToAccount() {
    }
    public void viewCustomerProfile() {
    }
}
