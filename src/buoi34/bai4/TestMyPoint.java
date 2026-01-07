package buoi34.bai4;

public class TestMyPoint {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(3, 4);
        System.out.println(p1.distance(5, 6)); // distance to point (5,6)

        MyPoint p2 = new MyPoint(5, 6);
        System.out.println(p1.distance(p2)); // distance to p2

        System.out.println(p1.distance()); // distance to origin

        // Test getters and setters
        p1.setX(8);
        p1.setY(6);
        System.out.println("x is: " + p1.getX());
        System.out.println("y is: " + p1.getY());
        p1.setXY(3, 0);
        System.out.println(p1.getXY()[0]);
        System.out.println(p1.getXY()[1]);
        System.out.println(p1);
    }
}
