// 318522018 Amitai Bloch
package objects;

import shapes.Point;

/**
 * class Velocity.
 * Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {

    private double dx;
    private double dy;

    /**
     * @param dx (double)
     * @param dy (double)
     * constructor for Velocity using dx and dy variables
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @param v (Velocity)
     * constructor for Velocity using dx and dy variables
     */
    public Velocity(Velocity v) {
        this.dx = v.getDx();
        this.dy = v.getDy();
    }

    /**
     * @param p (Point)
     * @return newP (Point)
     * Take a point with position (x,y) and return a new point
     * with position (x+dx, y+dy)
     */
    public Point applyToPoint(Point p) {
        Point newP = new Point(p.getX() + this.dx, p.getY() + this.dy);
        return newP;
    }

    /**
     * @return double
     * getDx-- return the dx value of this Velocity
     */
    public double getDx() {
        return dx;
    }

    /**
     * @return double
     * getDy-- return the dy value of this Velocity
     */
    public double getDy() {
        return dy;
    }

    /**
     * @param angle double
     * @param speed double
     * @return Velocity
     * fromAngleAndSpeed-- returns velocity calculated using given angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        angle = Math.toRadians(angle);
        double dx = Math.cos(angle) * speed;
        double dy = Math.sin(angle) * speed;
        return new Velocity(dx, dy);
    }

    /**
     * @param dx double
     * setDx-- sets the dx of this Velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * @param dy double
     * setDx-- sets the dy of this Velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}
