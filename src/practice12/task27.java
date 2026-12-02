import java.util.*;

class task27 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        interface Scalable { void scale(double factor); }
        static abstract class AbstractShape {
            final String name;
            AbstractShape(String name) { this.name = name; }
            abstract double area();
        }
        static class Circle extends AbstractShape implements Scalable {
            double radius;
            Circle(String n, double r) { super(n); radius = r; }
            public double area() { return Math.PI * radius * radius; }
            public void scale(double f) { radius *= f; }
        }
        static class Rectangle extends AbstractShape implements Scalable {
            double width, height;
            Rectangle(String n, double w, double h) { super(n); width=w; height=h; }
            public double area() { return width * height; }
            public void scale(double f) { width *= f; height *= f; }
        }
        static final class FixedStampSquare extends AbstractShape {
            final double side;
            FixedStampSquare(String n, double side) { super(n); this.side=side; }
            public double area() { return side * side; }
        }
        static void run() {
            header(27, "Поліморфні фігури");
            List<AbstractShape> shapes = new ArrayList<>(List.of(
                new Circle("Circle A", 2), new Rectangle("Rectangle A", 4, 5),
                new FixedStampSquare("Stamp A", 4), new Circle("Circle B", 1),
                new Rectangle("Rectangle B", 3, 6), new FixedStampSquare("Stamp B", 2)));
            Iterator<AbstractShape> it = shapes.iterator();
            while (it.hasNext()) if (it.next().area() < 15.0) it.remove();
            for (AbstractShape s : shapes) {
                if (s instanceof Scalable sc) sc.scale(1.5);
                System.out.printf("%s: площа %.2f%n", s.name, s.area());
            }
        }
    }
