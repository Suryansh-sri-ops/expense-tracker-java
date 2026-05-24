import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseTracker tracker = new ExpenseTracker();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("       EXPENSE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Add Expense");
            System.out.println("2. Add Income");
            System.out.println("3. View Balance");
            System.out.println("4. View Transactions");
            System.out.println("5. View Category Totals");
            System.out.println("6. Exit");
            System.out.println("=================================");

            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Category: ");
                    String expenseCategory = sc.next();

                    System.out.print("Enter Amount: ₹");
                    double expenseAmount = sc.nextDouble();

                    tracker.addExpense(expenseCategory, expenseAmount);
                    break;

                case 2:

                    System.out.print("Enter Category: ");
                    String incomeCategory = sc.next();

                    System.out.print("Enter Amount: ₹");
                    double incomeAmount = sc.nextDouble();

                    tracker.addIncome(incomeCategory, incomeAmount);
                    break;

                case 3:

                    System.out.println("\n💰 Current Balance: ₹"
                            + tracker.getBalance());

                    break;

                case 4:

                    tracker.showTransactions();
                    break;

                case 5:

                    tracker.showCategoryTotals();
                    break;

                case 6:

                    System.out.println("\n👋 Exiting Expense Tracker...");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("\n❌ Invalid Choice.");
            }
        }
    }
}