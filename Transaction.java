public class Transaction {
    public enum Type { INCOME, EXPENSE }

    private String id;
    private String description;
    private String category;
    private double amount;
    private String date;
    private Type type;

    public Transaction(String id, String description, String category, double amount, String date, Type type) {
        this.id = id;
        this.description = description;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.type = type;
    }

    // Getters
    public String getId()          { return id; }
    public String getDescription() { return description; }
    public String getCategory()    { return category; }
    public double getAmount()      { return amount; }
    public String getDate()        { return date; }
    public Type getType()          { return type; }

    @Override
    public String toString() {
        String sign = type == Type.INCOME ? "+" : "-";
        return String.format("[%s] %-25s | %-12s | %-10s | %s₹%-10.2f | %s",
                id, description, category, date, sign, amount, type);
    }
}
