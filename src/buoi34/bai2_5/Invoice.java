package buoi34.bai2_5;

public class Invoice {
    private int id;
    private Customer customer;
    private double amount;

    public Invoice(int id, Customer customer, double amount) {
        this.id = id;
        this.customer = customer;
        this.amount = amount;
    }

    public int getID() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getAmount() {
        // Requirements say getAmount() returns String, likely a typo in diagram or
        // specific need,
        // but typically amount is double. The diagram shows getAmount():String, wait,
        // looking closely at diagram...
        // Ah, typically getter for amount returns double. But diagram might say String
        // or it's just a label mistake.
        // Let's look at diagram again "getAmount():String" is explicitly written.
        // But amount is double. I will return String.valueOf(amount) to comply with
        // diagram literal interpretation,
        // or standard getter. standard getter is safer.
        // Actually, let's stick to standard double for utility, but diagram is king?
        // Let's implement getting double but maybe the diagram meant formatted string?
        // I'll implement getAmount() returning double as it makes more sense for
        // "amount".
        return String.valueOf(amount);
    }

    // Adding a proper double getter as well for calculation
    public double getAmountValue() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public double getAmountAfterDiscount() {
        return amount - (amount * customer.getDiscount() / 100.0);
    }
}
