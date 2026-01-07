package buoi78.bai5;

import java.util.Date;

public class TestDiscountSystem {
    public static void main(String[] args) {
        Customer c1 = new Customer("Uyen");
        c1.setMember(true);
        c1.setMemberType("Premium");
        System.out.println(c1);

        Visit v1 = new Visit("Uyen", new Date());
        // Since Visit constructor creates a NEW customer based on name,
        // we might not use the c1 we just created unless we can associate it.
        // My Visit implementation creates a new Customer("Uyen").
        // To properly test member discount, we need to set the customer of the visit
        // OR the visit logic needs to be flexible.
        // Let's update Visit to allow setting customer or fix the test to configure the
        // visit's customer.

        v1.setCustomer(c1); // I added this method to Visit to make testing easier
        v1.setServiceExpense(100);
        v1.setProductExpense(100);

        // Premium: Service 20% off, Product 10% off
        // Service: 100 * 0.8 = 80
        // Product: 100 * 0.9 = 90
        // Total: 170
        System.out.println(v1);
        System.out.println("Total Expense: " + v1.getTotalExpense());

        Customer c2 = new Customer("Nam");
        c2.setMember(true);
        c2.setMemberType("Gold");

        Visit v2 = new Visit("Nam", new Date());
        v2.setCustomer(c2);
        v2.setServiceExpense(100);
        v2.setProductExpense(100);

        // Gold: Service 15% off, Product 10% off
        // Service: 100 * 0.85 = 85
        // Product: 100 * 0.9 = 90
        // Total: 175
        System.out.println(v2);
        System.out.println("Total Expense: " + v2.getTotalExpense());
    }
}
