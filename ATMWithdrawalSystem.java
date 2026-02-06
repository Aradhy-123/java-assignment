import java.util.*;
class ATMWithdrawalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double withdraw = sc.nextDouble();
        if ((withdraw % 100 == 0) && (balance - withdraw >= 1000)) {
            balance -= withdraw;
            System.out.println("Transaction Successful!");
            System.out.println("Amount Withdrawn: " + withdraw);
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Transaction Failed!");
            if (withdraw % 100 != 0) {
                System.out.println("Reason: Withdrawal amount must be multiple of 100.");
            }
            if (balance - withdraw < 1000) {
                System.out.println("Reason: Minimum balance of 1000 must be maintained.");
            }
        }
        sc.close();
    }
}