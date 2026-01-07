package buoi34.bai5;

public class TestMyCircle {
    public static void main(String[] args) {
        MyCircle c1 = new MyCircle(1, 2, 3);
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Circumference: " + c1.getCircumference());

        MyCircle c2 = new MyCircle(new MyPoint(4, 6), 2);
        System.out.println(c2);
        System.out.println("Distance between circles: " + c1.distance(c2));
    }
}
