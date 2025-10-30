// 318522018 Amitai Bloch
package shapes;
import java.util.List;

/**
 * class Line.
 * creates a Line using two points
 */
public class Line {

    private Point start;
    private Point end;
    private static final double EPSILON  = 0.00001;
    /**
     * @param start (Point)
     * @param end (Point)
     * constructor for a line using start and end point variables
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * @param x1 (double)
     * @param y1 (double)
     * @param x2 (double)
     * @param y2 (double)
     * constructor for a line using x and y variables
     */
    public Line(double x1, double y1, double x2, double y2) {
        start = new Point(x1, y1);
        end = new Point(x2, y2);
    }

    /**
     * @return sqrt (double)
     * return the length of a line
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * @return middle (Point)
     * return the middle point of a line
     */
    public Point middle() {
        Point middle;
        middle = new Point((start.getX() + end.getX()) / 2, (start.getY() + end.getY()) / 2);
        return middle;
    }

    /**
     * @return start (Point)
     * return the start point of a line
     */
    public Point start() {
        return start;
    }

    /**
     * @return end (Point)
     * return the end point of a line
     */
    public Point end() {
        return end;
    }

    /**
     * @param other (Line)
     * @return boolean
     * Returns true if the lines intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {
        if (!(numEqual(this.start.getX(), this.end.getX()))
                && !(numEqual(other.start.getX(), other.end.getX()))) {
            double m1 = (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
            double m2 = (other.start.getY() - other.end.getY()) / (other.start.getX() - other.end.getX());
            double b1 = this.start.getY() - (m1 * this.start.getX());
            double b2 = other.start.getY() - (m2 * other.start.getX());
            if (m1 == m2) {
                if (b1 != b2) {
                    return false;
                }
                if (((this.start.getX() <= max(other.start.getX(), other.end.getX()))
                        && (this.start.getX() >= min(other.start.getX(), other.end.getX())))
                        || ((this.end.getX() <= max(other.start.getX(), other.end.getX()))
                        && (this.end.getX() >= min(other.start.getX(), other.end.getX())))
                        || ((other.start.getX() <= max(this.start.getX(), this.end.getX()))
                        && (other.start.getX() >= min(this.start.getX(), this.end.getX())))) {
                    return true;
                }
                return false;
            }
            double x1 = (b2 - b1) / (m1 - m2);
            if (((x1 < max(this.start.getX(), this.end.getX()))
                    || numEqual(x1, max(this.start.getX(), this.end.getX())))
                    && (x1 >= min(this.start.getX(), this.end.getX()))
                    && (x1 <= max(other.start.getX(), other.end.getX()))
                    && (x1 >= min(other.start.getX(), other.end.getX()))) {
                return true;
            }
            return false;
        } else if ((numEqual(this.start.getX(), this.end.getX()))
                && !(numEqual(other.start.getX(), other.end.getX()))) {
            if ((this.start.getX() <= max(other.start.getX(), other.end.getX()))
                    && (this.start.getX() >= min(other.start.getX(), other.end.getX()))) {
                double m2 = (other.start.getY() - other.end.getY()) / (other.start.getX() - other.end.getX());
                double b2 = other.start.getY() - (m2 * other.start.getX());
                double y2 = this.start.getX() * m2 + b2;
                if ((y2 <= max(this.start.getY(), this.end.getY()))
                        && (y2 >= min(this.start.getY(), this.end.getY()))) {
                    return true;
                }
                return false;
            }
            return false;
        } else if (!(numEqual(this.start.getX(), this.end.getX()))
                && (numEqual(other.start.getX(), other.end.getX()))) {
            if ((other.start.getX() <= max(this.start.getX(), this.end.getX()))
                    && (other.start.getX() >= min(this.start.getX(), this.end.getX()))) {
                double m1 = (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
                double b1 = this.start.getY() - (m1 * this.start.getX());
                double y1 = other.start.getX() * m1 + b1;
                if ((y1 <= max(other.start.getY(), other.end.getY()))
                        && (y1 >= min(other.start.getY(), other.end.getY()))) {
                    return true;
                }
            }
            return false;
        } else if (!(numEqual(this.start.getX(), other.start.getX()))) {
                return false;
            } else {
                if (((this.start.getX() <= max(other.start.getX(), other.end.getX()))
                        && (this.start.getX() >= min(other.start.getX(), other.end.getX())))
                        || ((this.end.getX() <= max(other.start.getX(), other.end.getX()))
                        && (this.end.getX() >= min(other.start.getX(), other.end.getX())))
                        || ((other.start.getX() <= max(this.start.getX(), this.end.getX()))
                        && (other.start.getX() >= min(this.start.getX(), this.end.getX())))) {
                    return true;
                }
                return false;
            }
    }

    /**
     * @param x1 (Double)
     * @param x2 (Double)
     * @return x1/x2 (double)
     * distance -- return the max number
     */
    public static double max(double x1, double x2) {
        if (x1 >= x2) {
            return x1;
        } else {
            return x2;
        }
    }

    /**
     * @param x1 (Double)
     * @param x2 (Double)
     * @return x1/x2 (double)
     * distance -- return the min number
     */
    public static double min(double x1, double x2) {
        if (x1 <= x2) {
            return x1;
        } else {
            return x2;
        }
    }

    /**
     * @param other (Line)
     * @return Point
     * Returns the intersection point if the lines intersect,
     * and null otherwise.
     */
    public Point intersectionWith(Line other) {
        if (!(numEqual(this.start.getX(), this.end.getX()))
                && !(numEqual(other.start.getX(), other.end.getX()))) {
            double m1 = (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
            double m2 = (other.start.getY() - other.end.getY()) / (other.start.getX() - other.end.getX());
            double b1 = this.start.getY() - (m1 * this.start.getX());
            double b2 = other.start.getY() - (m2 * other.start.getX());
            if (m1 == m2) {
                return null;
            }
            double x1 = (b2 - b1) / (m1 - m2);
            if ((x1 <= max(this.start.getX(), this.end.getX()))
                    && (x1 >= min(this.start.getX(), this.end.getX()))
                    && (x1 <= max(other.start.getX(), other.end.getX()))
                    && (x1 >= min(other.start.getX(), other.end.getX()))) {
                double y1 = x1 * m1 + b1;
                Point inter = new Point(x1, y1);
                return inter;
            }
            return null;
        } else if ((numEqual(this.start.getX(), this.end.getX()))
                && !(numEqual(other.start.getX(), other.end.getX()))) {
            if ((this.start.getX() <= max(other.start.getX(), other.end.getX()))
                    && (this.start.getX() >= min(other.start.getX(), other.end.getX()))) {
            double m2 = (other.start.getY() - other.end.getY()) / (other.start.getX() - other.end.getX());
            double b2 = other.start.getY() - (m2 * other.start.getX());
            double y2 = this.start.getX() * m2 + b2;
            if ((y2 <= max(this.start.getY(), this.end.getY()))
                    && (y2 >= min(this.start.getY(), this.end.getY()))) {
                Point inter = new Point(this.start.getX(), y2);
                return inter;
            }
            return null;
            }
            return null;
        } else if (!(numEqual(this.start.getX(), this.end.getX()))
                && (numEqual(other.start.getX(), other.end.getX()))) {
            double m1 = (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
            double b1 = this.start.getY() - (m1 * this.start.getX());
            double y1 = other.start.getX() * m1 + b1;
            if ((y1 <= max(other.start.getY(), other.end.getY()))
                    && (y1 >= min(other.start.getY(), other.end.getY()))) {
                Point inter = new Point(other.start.getX(), y1);
                return inter;
            }
            return null;
        } else {
            return null;
        }
    }

    /**
     * @param other (Line)
     * @return boolean
     * equals -- return true is the lines are equal, false otherwise
     */
    public boolean equals(Line other) {
        return ((this.start.equals(other.start) && this.end.equals(other.end))
                || (this.start.equals(other.end) && this.end.equals(other.start)));
    }

    /**
     * @param rect (Rectangle)
     * @return Point
     * If this line does not intersect with the rectangle, return null.
     * Otherwise, return the closest intersection point to the
     * start of the line.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        int size = 0;
        List<Point> list = rect.intersectionPoints(this);
        if (list.isEmpty()) {
            return null;
        }
        size = list.size();
        Point closest = new Point(list.get(0));
        double dis = this.start.distance(closest);
        for (int i = 1; i < size; i++) {
            if (dis > this.start.distance(list.get(i))) {
                dis = this.start.distance(list.get(i));
                closest = list.get(i);
            }
        }
        return closest;
    }
    /**
     * @param x (double)
     * @param y (double)
     * @param z (double)
     * @return boolean
     * checks if number is in range
     */
    public boolean inRange(double x, double y, double z) {
        return (x <= (Math.max(y, z) + EPSILON) && (x >= (Math.min(y, z) - EPSILON)));
    }
    /**
     * @param line (Line)
     * @param point (Point)
     * @return boolean
     * using inRange checks if number is on the line
     */
    public boolean isOnTheLine(Line line, Point point) {
        return inRange(point.getX(), line.start.getX(), line.end.getX())
                && inRange(point.getY(), line.start.getY(), line.end.getY());
    }
    /**
     * @param x1 (double)
     * @param x2 (double)
     * @return boolean
     * checks if two numbers are truly equal
     */
    public boolean numEqual(double x1, double x2) {
        if ((Math.max(x1, x2) - Math.min(x1, x2)) < EPSILON) {
            return true;
        }
        return false;
    }
}
