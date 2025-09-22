import java.util.Date;

public class Circle {
    private double radius;
    private Date dateCreated;

    public Circle() {
        this.radius = 1.0;
        this.dateCreated = new Date();
    }

    public Circle(double radius) {
        this.radius = radius;
        this.dateCreated = new Date();
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }

    public double getDiameter() {
        return 2 * radius;
    }

    public double getPerimeter() {
        return 2 * radius * Math.PI;
    }

    public void printCircle() {
        System.out.println("The circle is created on " + getDateCreated() +
                           " and the radius is " + radius);
    }

    public Date getDateCreated() {
        return dateCreated;
    }
}
