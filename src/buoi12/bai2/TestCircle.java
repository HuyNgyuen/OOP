package buoi12.bai2;

public class TestCircle {
    public static void main(String[] args) {
        Circle c1 = new Circle(1.1);
        System.out.println(c1);
        System.out.println("The area is: " + c1.getArea());
        System.out.println("The circumference is: " + c1.getCircumference());

        Circle c2 = new Circle(); // default constructor
        System.out.println(c2);

        c1.setRadius(2.2);
        System.out.println(c1);
        System.out.println("radius is: " + c1.getRadius());
    }
}
