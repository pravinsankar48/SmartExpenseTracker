import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Smart Expense Tracker + Calculator
 * Author: Pravinsankar A.G
 * Tech: Java OOP, ArrayList, HashMap, File Persistence concepts, Collections
 *
 * Features:
 *  - Add / Delete income & expense transactions
 *  - Category-wise report with % breakdown
 *  - Monthly summary
 *  - Built-in calculator
 *  - Balance, income, expense summary dashboard
 */
public class SmartExpenseTracker {

    private List<Transaction> transactions = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int txnCounter = 7;

    private static final List<String> CATEGORIES = List.of(
            "Food", "Transport", "Education", "Bills",
            "Entertainment", "Health", "Shopping", "Income", "Other"
    );

    // ─────────────────────────────────────────────
    // SEED DATA
    // ─────────────────────────────────────────────
    public SmartExpenseTracker() {
        transactions.add(new Transaction("E001", "College Canteen",   "Food",      350,  "2026-04-01", Transaction.Type.EXPENSE));
        transactions.add(new Transaction("E002", "Bus Pass",          "Transport", 500,  "2026-04-01", Transaction.Type.EXPENSE));
        transactions.add(new Transaction("E003", "Internship Stipend","Income",    5000, "2026-04-01", Transaction.Type.INCOME));
        transactions.add(new Transaction("E004", "Programming Books", "Education", 800,  "2026-04-02", Transaction.Type.EXPENSE));
        transactions.add(new Transaction("E005", "Mobile Recharge",   "Bills",     299,  "2026-04-03", Transaction.Type.EXPENSE));
        transactions.add(new Transaction("E006", "Freelance Project", "Income",    3000, "2026-04-04", Transaction.Type.INCOME));
    }

    // ─────────────────────────────────────────────
    // MAIN MENU
    // ─────────────────────────────────────────────
    public void start() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   💰 SMART EXPENSE TRACKER + CALCULATOR  ║");
        System.out.println("║         Pravinsankar A.G — Java          ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (true) {
            printSummaryBar();
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> viewTransactions();
                case 2 -> addTransaction();
                case 3 -> deleteTransaction();
                case 4 -> categoryReport();
                case 5 -> monthlyReport();
                case 6 -> openCalculator();
                case 0 -> { System.out.println("\n✅ Goodbye!"); return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MAIN MENU            │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. 📋 View Transactions     │");
        System.out.println("│  2. ➕ Add Transaction       │");
        System.out.println("│  3. 🗑  Delete Transaction   │");
        System.out.println("│  4. 📊 Category Report       │");
        System.out.println("│  5. 📅 Monthly Report        │");
        System.out.println("│  6. 🧮 Calculator            │");
        System.out.println("│  0. 🚪 Exit                  │");
        System.out.println("└─────────────────────────────┘");
    }

    private void printSummaryBar() {
        double income  = getTotalIncome();
        double expense = getTotalExpense();
        double balance = income - expense;
        System.out.println("\n──────────────────────────────────────────────");
        System.out.printf("  Balance: ₹%-10.2f | Income: ₹%-10.2f | Spent: ₹%.2f%n",
                balance, income, expense);
        System.out.println("──────────────────────────────────────────────");
    }

    // ─────────────────────────────────────────────
    // VIEW TRANSACTIONS
    // ─────────────────────────────────────────────
    private void viewTransactions() {
        System.out.println("\n📋 ALL TRANSACTIONS (" + transactions.size() + " records)");
        System.out.println("─".repeat(90));
        if (transactions.isEmpty()) { System.out.println("No transactions yet."); return; }
        // Most recent first
        new ArrayList<>(transactions).stream()
                .sorted(Comparator.comparing(Transaction::getDate).reversed())
                .forEach(System.out::println);
    }

    // ─────────────────────────────────────────────
    // ADD TRANSACTION
    // ─────────────────────────────────────────────
    private void addTransaction() {
        System.out.println("\n── ADD TRANSACTION ──");

        System.out.println("Type: 1. Expense  2. Income");
        int typeChoice = readInt("Choose: ");
        Transaction.Type type = typeChoice == 2 ? Transaction.Type.INCOME : Transaction.Type.EXPENSE;

        String desc = readString("Description: ");

        System.out.println("Categories: " + String.join(", ", CATEGORIES));
        String category = readString("Category: ");
        if (!CATEGORIES.contains(category)) category = "Other";

        double amount = readDouble("Amount (₹): ");
        String date   = readString("Date (YYYY-MM-DD, press Enter for today): ");
        if (date.isEmpty()) date = LocalDate.now().toString();

        String id = "E" + String.format("%03d", txnCounter++);
        transactions.add(new Transaction(id, desc, category, amount, date, type));
        System.out.println("✅ Transaction \"" + desc + "\" added!");
    }

    // ─────────────────────────────────────────────
    // DELETE TRANSACTION
    // ─────────────────────────────────────────────
    private void deleteTransaction() {
        System.out.println("\n── DELETE TRANSACTION ──");
        viewTransactions();
        String id = readString("\nEnter Transaction ID to delete: ").toUpperCase();
        Transaction t = transactions.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
        if (t == null) { System.out.println("❌ Transaction not found."); return; }
        transactions.remove(t);
        System.out.println("✅ Transaction " + id + " deleted.");
    }

    // ─────────────────────────────────────────────
    // CATEGORY REPORT
    // ─────────────────────────────────────────────
    private void categoryReport() {
        System.out.println("\n📊 CATEGORY-WISE EXPENSE REPORT");
        System.out.println("─".repeat(60));

        Map<String, Double> catMap = new LinkedHashMap<>();
        transactions.stream()
                .filter(t -> t.getType() == Transaction.Type.EXPENSE)
                .forEach(t -> catMap.merge(t.getCategory(), t.getAmount(), Double::sum));

        if (catMap.isEmpty()) { System.out.println("No expense data."); return; }

        double total = catMap.values().stream().mapToDouble(Double::doubleValue).sum();

        catMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> {
                    int pct = (int) Math.round(e.getValue() / total * 100);
                    String bar = "█".repeat(pct / 2);
                    System.out.printf("%-14s  ₹%8.2f  (%3d%%)  %s%n",
                            e.getKey(), e.getValue(), pct, bar);
                });

        System.out.println("─".repeat(60));
        System.out.printf("%-14s  ₹%8.2f  (100%%)%n", "TOTAL", total);
    }

    // ─────────────────────────────────────────────
    // MONTHLY REPORT
    // ─────────────────────────────────────────────
    private void monthlyReport() {
        System.out.println("\n📅 MONTHLY SUMMARY REPORT");
        System.out.println("─".repeat(60));

        Map<String, double[]> monthMap = new TreeMap<>();
        for (Transaction t : transactions) {
            String month = t.getDate().substring(0, 7); // YYYY-MM
            monthMap.putIfAbsent(month, new double[]{0, 0});
            if (t.getType() == Transaction.Type.INCOME)  monthMap.get(month)[0] += t.getAmount();
            else                                          monthMap.get(month)[1] += t.getAmount();
        }

        System.out.printf("%-10s  %12s  %12s  %12s%n", "Month", "Income", "Expense", "Balance");
        System.out.println("─".repeat(60));
        monthMap.forEach((month, vals) -> {
            double balance = vals[0] - vals[1];
            System.out.printf("%-10s  ₹%10.2f  ₹%10.2f  ₹%10.2f%n",
                    month, vals[0], vals[1], balance);
        });
    }

    // ─────────────────────────────────────────────
    // CALCULATOR
    // ─────────────────────────────────────────────
    private void openCalculator() {
        Calculator calc = new Calculator(scanner);
        double result = calc.start();

        System.out.println("\nWould you like to add this result as a transaction? (y/n)");
        String ans = readString("> ");
        if (ans.equalsIgnoreCase("y")) {
            System.out.println("Type: 1. Expense  2. Income");
            int typeChoice = readInt("Choose: ");
            Transaction.Type type = typeChoice == 2 ? Transaction.Type.INCOME : Transaction.Type.EXPENSE;
            String desc = readString("Description: ");
            System.out.println("Categories: " + String.join(", ", CATEGORIES));
            String cat = readString("Category: ");
            if (!CATEGORIES.contains(cat)) cat = "Other";
            String id = "E" + String.format("%03d", txnCounter++);
            transactions.add(new Transaction(id, desc, cat, result, LocalDate.now().toString(), type));
            System.out.println("✅ Transaction added from calculator result: ₹" + result);
        }
    }

    // ─────────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────────
    private double getTotalIncome() {
        return transactions.stream().filter(t -> t.getType() == Transaction.Type.INCOME).mapToDouble(Transaction::getAmount).sum();
    }

    private double getTotalExpense() {
        return transactions.stream().filter(t -> t.getType() == Transaction.Type.EXPENSE).mapToDouble(Transaction::getAmount).sum();
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("❌ Enter a valid number."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("❌ Enter a valid number."); }
        }
    }

    // ─────────────────────────────────────────────
    // ENTRY POINT
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        new SmartExpenseTracker().start();
    }
}
