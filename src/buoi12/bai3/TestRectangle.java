package buoi12.bai3;

public class TestRectangle {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(1.2f, 3.4f);
        System.out.println(r1);
        System.out.println("length is: " + r1.getLength());
        System.out.println("width is: " + r1.getWidth());
        System.out.println("area is: " + r1.getArea());
        System.out.println("perimeter is: " + r1.getPerimeter());

        Rectangle r2 = new Rectangle();
        System.out.println(r2);

        r2.setLength(5.6f);
        r2.setWidth(7.8f);
        System.out.println(r2);
        System.out.println("length is: " + r2.getLength());
        System.out.println("width is: " + r2.getWidth());
        System.out.println("area is: " + r2.getArea());
        System.out.println("perimeter is: " + r2.getPerimeter());
    }
}
