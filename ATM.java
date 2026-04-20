package Bank;
import java.util.HashMap;
import java.util.Scanner;

public class ATM {
    static HashMap<Integer, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample account
        accounts.put(1001, new Account(1001, 1234, 5000));

        System.out.println("===== ATM SYSTEM =====");
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        Account user = accounts.get(accNo);

        if (user == null || !user.validatePin(pin)) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Login successful!");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: Rs." + user.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    user.deposit(dep);
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double wd = sc.nextDouble();
                    user.withdraw(wd);
                    break;

                case 4:
                    user.showTransactions();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}