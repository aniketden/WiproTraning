package Day3;

interface Polygon {
    double getArea();

    default double getPerimeter(int... sides) {
        int s = 0;
        for (int a : sides) {
            s += s;
        }
        return s;
    }

    static String shapeInfo() {
        return "Polygon shapes example";
    }
}

class Rectangle implements Polygon {
    int len, wid;

    Rectangle(int l, int w) {
        len = l;
        wid = w;
    }

    public double getArea() {
        return len * wid;
    }
}

class Triangle implements Polygon {
    int ba, he;

    Triangle(int b, int h) {
        ba = b;
        he = h;
    }

    public double getArea() {
        return 0.5 * ba * he;
    }
}

public class Q1 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        Triangle t = new Triangle(6, 4);

        System.out.println("Rectangle Area: " + r.getArea());
        System.out.println("Triangle Area: " + t.getArea());

        System.out.println("Perimeter: " + r.getPerimeter(10, 5, 10, 5));

        System.out.println(Polygon.shapeInfo());
    }
}