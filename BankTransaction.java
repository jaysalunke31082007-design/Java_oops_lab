import transaction.Account;
import reports.TransactionReport;
import java.util.Scanner;

public class BankTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String no = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();

        Account acc = new Account(no, bal);

        int choice;
        do {
            System.out.println("\n1. Deposit\n2. Withdraw\n3. Generate Report\n4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;
                case 3:
                    TransactionReport.generate(acc);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
        sc.close();
    }
}
