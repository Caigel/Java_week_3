public abstract class GeometricObject implements Comparable<GeometricObject> {

    // Abstract method to be implemented by subclasses to calculate the area
    public abstract double getArea();

    @Override
    public int compareTo(GeometricObject other) {
        return Double.compare(this.getArea(), other.getArea());
    }

    public static GeometricObject max(GeometricObject g1, GeometricObject g2) {
        if (g1.compareTo(g2) > 0) {
            return g1;
        } else {
            return g2;
        }
    }
}
