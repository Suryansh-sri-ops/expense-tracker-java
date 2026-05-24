import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseTracker {

    private ArrayList<Transaction> transactions;

    private final String FILE_NAME = "expenses.txt";

    public ExpenseTracker() {

        transactions = new ArrayList<>();

        loadTransactions();
    }
    public void showCategoryTotals() {

        if (transactions.isEmpty()) {

            System.out.println("\n⚠ No Transactions Found.");
            return;
        }

        HashMap<String, Double> categoryTotals =
                new HashMap<>();

        for (Transaction t : transactions) {

            if (t.getType().equals("Expense")) {

                String category = t.getCategory();

                double currentAmount =
                        categoryTotals.getOrDefault(category, 0.0);

                categoryTotals.put(
                        category,
                        currentAmount + t.getAmount()
                );
            }
        }

        System.out.println("\n====== CATEGORY TOTALS ======");

        for (String category : categoryTotals.keySet()) {

            System.out.println(
                    category + " : ₹" +
                            categoryTotals.get(category)
            );
        }

        System.out.println("=============================");
    }

    public void addExpense(String category, double amount) {

        Transaction t =
                new Transaction("Expense", category, amount);

        transactions.add(t);

        saveTransaction(t);

        System.out.println("\n✅ Expense Added Successfully!");
    }

    public void addIncome(String category, double amount) {

        Transaction t =
                new Transaction("Income", category, amount);

        transactions.add(t);

        saveTransaction(t);

        System.out.println("\n✅ Income Added Successfully!");
    }

    public double getBalance() {

        double balance = 0;

        for (Transaction t : transactions) {

            if (t.getType().equals("Income")) {
                balance += t.getAmount();
            } else {
                balance -= t.getAmount();
            }
        }

        return balance;
    }

    public void showTransactions() {

        if (transactions.isEmpty()) {

            System.out.println("\n⚠ No Transactions Found.");
            return;
        }

        System.out.println("\n========= TRANSACTIONS =========");

        for (Transaction t : transactions) {
            t.display();
        }

        System.out.println("----------------------------------");
    }

    private void saveTransaction(Transaction t) {

        try {

            FileWriter fw =
                    new FileWriter(FILE_NAME, true);

            BufferedWriter bw =
                    new BufferedWriter(fw);

            bw.write(t.toString());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error Saving Transaction.");
        }
    }

    private void loadTransactions() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_NAME)
                    );

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String type = data[0];
                String category = data[1];
                double amount =
                        Double.parseDouble(data[2]);

                transactions.add(
                        new Transaction(type, category, amount)
                );
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error Loading Transactions.");
        }
    }
}