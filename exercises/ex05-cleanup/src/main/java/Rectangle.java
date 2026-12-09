/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the rectangle's width
     * @param h the rectangle's height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the rectangle's area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle's width and height by the given factor.
     *
     * @param factor the number to multiply each dimension by
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns whether this rectangle's area is larger than the other rectangle's area.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a larger area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}