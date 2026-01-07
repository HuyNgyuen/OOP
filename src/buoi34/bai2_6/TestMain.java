package buoi34.bai2_6;

public class TestMain {
    public static void main(String[] args) {
        Customer c1 = new Customer(88, "Tan Ah Teck", 'm');
        System.out.println(c1);

        Account acc1 = new Account(101, c1, 888.8);
        System.out.println(acc1);

        acc1.deposit(100);
        System.out.println(acc1);

        acc1.withdraw(9999); // Error
        System.out.println(acc1);

        acc1.withdraw(100);
        System.out.println(acc1);
    }
}
