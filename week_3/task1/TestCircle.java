public class TestCircle {
    public static void main(String[] args) {
        // Create a Circle object with radius 5
        Circle circle = new Circle(5);

        // Print circle information
        circle.printCircle();

        // Print area, perimeter, and diameter of the circle
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
        System.out.println("Diameter: " + circle.getDiameter());
    }
}
