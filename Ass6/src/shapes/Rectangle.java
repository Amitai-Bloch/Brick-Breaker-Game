// 318522018 Amitai Bloch
package shapes;
import java.util.ArrayList;
import java.util.List;

/**
 * class Rectangle.
 * creates a Rectangle using two points
 */
public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;
    private java.awt.Color color;

    /**
     * @param upperLeft (Point)
     * @param width (double)
     * @param height (double)
     * constructor for a rectangle using upperleft point plus given width and height
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * @param upperLeft (Point)
     * @param width (double)
     * @param height (double)
     * @param color (java.awt.Color)
     * constructor for a rectangle using upperleft point plus given width and height and color
     */
    public Rectangle(Point upperLeft, double width, double height, java.awt.Color color) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    /**
     * @param rect (Rectangle)
     * constructor for a rectangle using a rectangle
     */
    public Rectangle(Rectangle rect) {
        this.upperLeft = rect.getUpperLeft();
        this.width = rect.getWidth();
        this.height = rect.getHeight();
    }

    /**
     * @return list (Point)
     * @param line (Line)
     * Return a (possibly empty) List of intersection points
     * with the specified line.
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        List<Point> list = new ArrayList<Point>();
        Line leftLine = this.getLeftLine();
        if ((leftLine.isIntersecting(line)) && (leftLine.intersectionWith(line) != null)) {
            list.add(leftLine.intersectionWith(line));
        }
        Line upLine = this.getUpLine();
        if ((upLine.isIntersecting(line)) && (upLine.intersectionWith(line) != null)) {
            list.add(upLine.intersectionWith(line));
        }
        Line rightLine = this.getRightLine();
        if ((rightLine.isIntersecting(line)) && (rightLine.intersectionWith(line) != null)) {
            list.add(rightLine.intersectionWith(line));
        }
        Line downLine = this.getDownLine();
        if ((downLine.isIntersecting(line)) && (downLine.intersectionWith(line) != null)) {
            list.add(downLine.intersectionWith(line));
        }
        return list;
    }

    /**
     * @return Point
     * returns the upperleft point of a rectangle.
     */
    public Point getUpperLeft() {
        return this.upperLeft;
    }

    /**
     * @return double
     * returns the height of a rectangle.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * @return double
     * returns the width of a rectangle.
     */
    public double getWidth() {
        return this.width;
    }

    /**.
     * @return Line
     * returns top line of rectangle
     */
    public Line getUpLine() {
        Point point = new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY());
        Line line = new Line(this.upperLeft, point);
        return line;
    }
    /**.
     * @return Line
     * returns left line of rectangle
     */
    public Line getLeftLine() {
        Point point = new Point(this.upperLeft.getX(), (this.upperLeft.getY() + this.height));
        Line line = new Line(this.upperLeft, point);
        return line;
    }
    /**.
     * @return line
     * returns right line of rectangle
     */
    public Line getRightLine() {
        Point point1 = new Point((this.upperLeft.getX() + this.width), this.upperLeft.getY());
        Point point2 = new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY()
                + this.height);
        Line line = new Line(point1, point2);
        return line;
    }
    /**.
     * @return Line
     * returns down line of rectangle
     */
    public Line getDownLine() {
        Point point1 = new Point(this.upperLeft.getX(), this.upperLeft.getY()
                + this.height);
        Point point2 = new Point(this.upperLeft.getX() + this.width, this.upperLeft.getY()
                + this.height);
        Line line = new Line(point1, point2);
        return line;
    }
}
