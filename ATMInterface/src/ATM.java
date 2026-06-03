package Codsoft.ATMInterface.src;
import java.util.Scanner;

public class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            
            switch (choice) {

                case 1:
                    System.out.println("Balance: ₹" +
                            account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    System.out.println("Deposit Successful");
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double withdraw = sc.nextDouble();

                    if (account.withdraw(withdraw))
                        System.out.println("Withdrawal Successful");
                    else
                        System.out.println("Insufficient Balance");

                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        
    }
}