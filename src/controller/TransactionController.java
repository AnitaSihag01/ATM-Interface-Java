package controller;

import operation.TransactionOperation;

import java.util.Scanner;

public class TransactionController {
    public void show() {
        try {
            int ch;
            Scanner sc = new Scanner(System.in);
            TransactionOperation to = new TransactionOperation();
                System.out.println("Press 1 To Check Balance");
                System.out.println("Press 2 To Deposit");
                System.out.println("Press 3 For Withdraw Money");
                System.out.println("Press 4 For Transfer");
                System.out.println("Press 5 To View Customer Profile");
                System.out.println("Press 6 For Exit");
                System.out.println("Enter Your Choice");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        to.checkBalance();
                        break;
                    case 2:
                        to.depositMoney();
                        break;
                    case 3:
                        to.withdrawMoney();
                        break;
                    case 4:
                        to.transferToAccount();
                        break;
                    case 5:
                        to.viewCustomerProfile();
                        break;
                    case 6:
                        System.out.println("Exited Successfully");
                        break;
                    default:
                        System.out.println("Only Choose From Above options");

                }
        }catch (Exception e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
