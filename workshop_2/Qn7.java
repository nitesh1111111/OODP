package workshop_2;

public class Qn7 {
    static abstract class Shape {
        abstract double area();
    }
    static class Circle extends Shape {
        double r;
        Circle(double r) { this.r = r; }
        double area() { return Math.PI * r * r; }
    }
    static class Rectangle extends Shape {
        double l, w;
        Rectangle(double l, double w) { this.l = l; this.w = w; }
        double area() { return l * w; }
    }

    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);
        System.out.println("Circle area: " + c.area());
        System.out.println("Rectangle area: " + r.area());
    }
}