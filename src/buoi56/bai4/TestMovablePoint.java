package buoi56.bai4;

public class TestMovablePoint {
    public static void main(String[] args) {
        Point p1 = new Point(1.1f, 2.2f);
        System.out.println(p1);

        MovablePoint mp1 = new MovablePoint(1.1f, 2.2f, 0.5f, 0.5f);
        System.out.println(mp1);

        mp1.move();
        System.out.println(mp1);

        mp1.move();
        System.out.println(mp1);
    }
}
