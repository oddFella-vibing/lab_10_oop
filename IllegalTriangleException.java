
public class IllegalTriangleException extends Exception {
    public IllegalTriangleException(String s, double side1, double side2, double side3) {
        super(s + "\nside1: " + side1 + "\nside2: " + side2 + "\nside3: " + side3);

    }
}
