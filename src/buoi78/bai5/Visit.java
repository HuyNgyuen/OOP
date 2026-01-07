package buoi78.bai5;

import java.util.Date;

public class Visit {
    private Customer customer;
    private Date date;
    private double serviceExpense;
    private double productExpense;

    public Visit(String name, Date date) {
        this.customer = new Customer(name); // Note: Diagram shows Visit has Customer.
        // But constructor takes name. It implies Visit creates Customer or we should
        // look closer.
        // "Visit(name:String, date:Date)" suggests looking up or creating customer.
        // Since we don't have a database, creating a new Customer object seems
        // appropriate or just passed in.
        // Wait, typically we'd pass the Customer object or look it up.
        // Given the signature, we construct a generic Customer.
        // But test might set member type later.
        // Let's assume we create a new customer with that name.
        this.date = date;
    }

    // Helper to set customer more explicitly if needed
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getName() {
        return customer.getName();
    }

    public double getServiceExpense() {
        return serviceExpense;
    }

    public void setServiceExpense(double ex) {
        this.serviceExpense = ex;
    }

    public double getProductExpense() {
        return productExpense;
    }

    public void setProductExpense(double ex) {
        this.productExpense = ex;
    }

    public double getTotalExpense() {
        double serviceDiscount = 0.0;
        double productDiscount = 0.0;

        if (customer.isMember()) {
            serviceDiscount = DiscountRate.getServiceDiscountRate(customer.getMemberType());
            productDiscount = DiscountRate.getProductDiscountRate(customer.getMemberType());
        }

        return (serviceExpense * (1 - serviceDiscount)) + (productExpense * (1 - productDiscount));
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Visit[customer=" + customer + ",date=" + date + ",serviceExpense=" + serviceExpense +
                ",productExpense=" + productExpense + ",totalExpense=" + getTotalExpense() + "]";
    }
}
