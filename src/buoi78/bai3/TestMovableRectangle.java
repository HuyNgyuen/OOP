package buoi78.bai3;

public class TestMovableRectangle {
    public static void main(String[] args) {
        MovableRectangle m1 = new MovableRectangle(0, 0, 10, 10, 2, 2);
        System.out.println(m1);

        m1.moveUp();
        System.out.println("After moveUp: " + m1);

        m1.moveRight();
        System.out.println("After moveRight: " + m1);
    }
}
