package buoi56.bai1;

public class Cylinder extends Circle {
    private double height = 1.0;

    public Cylinder() {
        super();
    }

    public Cylinder(double radius) {
        super(radius);
    }

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return getArea() * height;
    }

    // Usually typical behavior is to override getArea to surface area of cylinder,
    // but requirement is just inheritance. Diagram doesn't show getArea override in
    // Cylinder,
    // just getVolume. But typically in math area of cylinder is not circle area.
    // However, sticking to diagram, getVolume uses getArea() (from base).
    // Diagram does NOT show getArea() inside Cylinder, so we inherit circle's area
    // (base area).

    // toString override? Diagram doesn't explicitly show toString in Cylinder or
    // inheritance arrow for toString
    // But usually we override. Wait, diagram doesn't show toString in Cylinder.
    // I will override it to include height for better testing.
    // Actually, let's look at diagram again.
    // Ah, wait. The diagram for Cylinder DOES NOT show toString.
    // But for debugging I should probably add it or rely on Circle's.
    // I will add a simple one implicitly or explicitly if generally good practice.
    // Let's add it.

    @Override
    public String toString() {
        return "Cylinder[" + super.toString() + ",height=" + height + "]";
    }
}
