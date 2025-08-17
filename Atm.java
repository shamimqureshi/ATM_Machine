package project;
import java.util.Scanner;

public class Atm {
    // Account balance (default 0.0)
    float Balance;

    // Fixed PIN for authentication
    int PIN = 7972;

    // Scanner object for user input
    Scanner sc = new Scanner(System.in);

    // Method to check entered PIN
    public void checkpin(){
        System.out.println("Enter Your PIN: ");
        int enterdpin = sc.nextInt();   // take input from user
        if (enterdpin == PIN){          // check if entered PIN is correct
            menu();                     // show ATM menu
        }else{
            System.out.println("Enter A Valid PIN");  // invalid PIN
        }
    }

    // ATM Menu (shows options to user)
    public void menu(){
        System.out.println("Enter Your Choice");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. EXIT");

        int opt = sc.nextInt();   // read user choice

        if (opt == 1){
            checkBalance();       // option 1 → check balance
        }else if (opt == 2){
            withdrawMoney();      // option 2 → withdraw
        } else if (opt == 3) {
            DepositeMoney();      // option 3 → deposit
        }else if (opt ==4){
            return;               // option 4 → exit (returns from menu)
        }else {
            System.out.println("Enter A Valid Choice"); // invalid choice
        }
    }

    // Method to check account balance
    public void checkBalance(){
        System.out.println("Balance: " + Balance);
        menu();   // go back to menu
    }

    // Method to withdraw money
    public void withdrawMoney(){
        System.out.println("Enter Amount To Withdraw");
        float amount = sc.nextFloat();   // take amount from user
        if (amount > Balance){           // check if enough balance
            System.out.println("Insufficient Balance");
        }else {
            Balance = Balance - amount;  // deduct balance
            System.out.println("Money Withdraw Successfully");
        }
        menu();  // return to menu
    }

    // Method to deposit money
    public void DepositeMoney(){
        System.out.println("Enter The Amount");
        float amount = sc.nextFloat();   // take amount from user
        Balance = Balance + amount;      // add to balance
        System.out.println("Money Deposited Successfully");
        menu();   // go back to menu
    }
}
