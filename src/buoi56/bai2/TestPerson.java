package buoi56.bai2;

public class TestPerson {
    public static void main(String[] args) {
        Student s1 = new Student("Tan Ah Teck", "1 Happy Ave", "NB", 2018, 999.9);
        System.out.println(s1);

        Staff t1 = new Staff("Ah Teck", "8888", "Havard", 100.1);
        System.out.println(t1);

        // Test Setters
        s1.setAddress("New Address 1");
        s1.setFee(2000.0);
        System.out.println(s1);

        t1.setAddress("New Address 2");
        t1.setPay(5000.0);
        System.out.println(t1);
    }
}
