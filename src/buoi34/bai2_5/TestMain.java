package buoi34.bai2_5;

public class TestMain {
    public static void main(String[] args) {
        Customer c1 = new Customer(88, "Tan Ah Teck", 10);
        System.out.println(c1);

        c1.setDiscount(8);
        System.out.println(c1);
        System.out.println("id is: " + c1.getID());
        System.out.println("name is: " + c1.getName());
        System.out.println("discount is: " + c1.getDiscount());

        Invoice inv1 = new Invoice(101, c1, 888.8);
        System.out.println(inv1.getAmountAfterDiscount());
    }
}
