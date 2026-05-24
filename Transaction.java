public class Transaction {

    private String type;
    private String category;
    private double amount;

    public Transaction(String type, String category, double amount) {
        this.type = type;
        this.category = category;
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public void display() {

        System.out.println("----------------------------------");
        System.out.println("Type      : " + type);
        System.out.println("Category  : " + category);
        System.out.println("Amount    : ₹" + amount);
    }

    @Override
    public String toString() {

        return type + "," + category + "," + amount;
    }
}