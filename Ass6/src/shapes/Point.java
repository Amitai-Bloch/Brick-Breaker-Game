// 318522018 Amitai Bloch
package shapes;
/**
 * class Point.
 * creates a point
 */
public class Point {
    private double x;
    private double y;


    /**
     * @param x (double)
     * @param y (double)
     * constructor for a point using x and y variables
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @param p (Point)
     * constructor for a point using a point
     */
    public Point(Point p) {
        this.x = p.getX();
        this.y = p.getY();
    }

    /**
     * @param other (Point)
     * @return sqrt (double)
     * distance -- return the distance of this point to the other point
     */
    public double distance(Point other) {
        double sqrt;
        sqrt = Math.sqrt(((this.x - other.x) * (this.x - other.x)) + ((this.y - other.y) * (this.y - other.y)));
        return sqrt;
    }

    /**
     * @param other (Point)
     * @return boolean
     * equals -- return true is the points are equal, false otherwise
     */
    public boolean equals(Point other) {
        return (this.x == other.x) && (this.y == other.y);
    }

    /**
     * @return double
     * getX-- return the x value of this Point
     */
    public double getX() {
        return this.x;
    }

    /**
     * @return double
     * getY-- return the y value of this Point
     */
    public double getY() {
        return this.y;
    }

    /**
     * @param x double
     * setX-- sets the x value of this Point
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * @param y double
     * setY-- sets the y value of this Point
     */
    public void setY(double y) {
        this.y = y;
    }
}
