package buoi56.bai3;

public class TestPoint {
    public static void main(String[] args) {
        Point2D p2a = new Point2D(1, 2);
        System.out.println(p2a);
        p2a.setXY(3, 4);
        System.out.println(p2a);

        Point3D p3a = new Point3D(11, 12, 13);
        System.out.println(p3a);

        p3a.setXYZ(21, 22, 23);
        System.out.println(p3a);

        System.out.println("x is: " + p3a.getX());
        System.out.println("y is: " + p3a.getY());
        System.out.println("z is: " + p3a.getZ());
    }
}
