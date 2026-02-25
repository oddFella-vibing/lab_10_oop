
public class Lab10_3 {
    public static void main(String[] args) {
        try {
            Triangle t1 = new Triangle(2, 2, 2.5);
            System.out.println("Perimeter for t1: " + t1.getPerimeter());
            System.out.println("Area for t1: " + t1.getArea());
            Triangle t2 = new Triangle(1, 2, 3); // This will fail
        } catch (IllegalTriangleException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

class Triangle {
    private double side1, side2, side3;

    public Triangle(double side1, double side2, double side3)
            throws IllegalTriangleException {
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new IllegalTriangleException("Illegal Triangle.", side1, side2, side3);
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
}
