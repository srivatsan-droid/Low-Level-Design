package OOPSRevision;

class Rectangle {
    private int length;
    private int width;

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int area() {                 // no static, no parameters
        return length * width;
    }

    public int perimeter() {
        return 2 * (length + width);
    }
}

public class RectangleMain {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(1, 2);
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
    }
}