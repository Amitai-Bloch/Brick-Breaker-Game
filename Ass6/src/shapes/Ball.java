// 318522018 Amitai Bloch
package shapes;
import biuoop.DrawSurface;
import game_system.CollisionInfo;
import game_system.GameLevel;
import game_system.GameEnvironment;
import objects.Block;
import objects.HitListener;
import objects.HitNotifier;
import objects.Velocity;
import sprites.Sprite;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * class Ball.
 * creates a Ball (circle)
 */
public class Ball implements Sprite, HitNotifier {
    private Point center;
    private int r;
    private java.awt.Color color;
    private Velocity v;
    private GameEnvironment ge;
    private List<HitListener> hitListeners;

    /**
     * @param center (Point)
     * @param r (int)
     * @param color Color
     * constructor for a Ball given a certain point
     */
    public Ball(Point center, int r, java.awt.Color color) {
        this.center = center;
        this.r = r;
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        Block meaningless = new Block(new Rectangle(new Point(0, 0), 0, 0), Color.white);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(meaningless, hitter);
        }
    }

    /**
     * @param x (int)
     * @param y (int)
     * @param r (int)
     * @param color Color
     * @param ge GameEnvironment
     * constructor for a Ball given variables of a point
     */
    public Ball(int x, int y, int r, java.awt.Color color,  GameEnvironment ge) {
        this.center = new Point(x, y);
        this.r = r;
        this.color = color;
        this.ge = ge;
        this.hitListeners = new ArrayList<>();
    }

    /**
     * @return int
     * getX-- return the x value of this Point
     */
    public int getX() {
        return (int) this.center.getX();
    }
    /**
     * @return int
     * getY-- return the y value of this Point
     */
    public int getY() {
        return (int) this.center.getY();
    }
    /**
     * @return int
     * getSize-- return the radius value of this Ball
     */
    public int getSize() {
        return this.r;
    }
    /**
     * @return color
     * getX-- return the color value of this Ball
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * @param surface DrawSurface
     * draw the ball on the given DrawSurface
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle((int) this.center.getX(), (int) this.center.getY(), this.r);
    }

    /**
     * moves the ball one step.
     */
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * @param v Velocity
     * sets the velocity given a certain v
     */
    public void setVelocity(Velocity v) {
        this.v = new Velocity(v.getDx(), v.getDy());
    }

    /**
     * @param dx double
     * @param dy double
     * sets the velocity given parameters of a velocity
     */
    public void setVelocity(double dx, double dy) {
        this.v = new Velocity(dx, dy);
    }

    /**
     * @return Velocity
     */
    public Velocity getVelocity() {
        return this.v;
    }

    /**.
     * moves a ball one step
     */
    public void moveOneStep() {
        Point end = this.getVelocity().applyToPoint(this.center);
        Point newEnd = this.getVelocity().applyToPoint(end);
        Line trajectory = new Line(this.center, newEnd);
        if (newEnd.getY() >= 600) {
            this.notifyHit(this);
        }
        CollisionInfo info = this.ge.getClosestCollision(trajectory);
        if (info == null) {
            this.setCenter(end);
            return;
        } else {
            info.collisionObject().hit(this, info.collisionPoint(), this.v);
            this.center = this.getVelocity().applyToPoint(this.center);
        }
    }

    /**
     * @param center Point.
     * sets the center of the ball
     */
    public void setCenter(Point center) {
        this.center = center;
    }

    /**
     * @param ge GameEnvironment.
     * sets the GameEnvironment of the ball
     */
    public void setGameEnvironment(GameEnvironment ge) {
        this.ge = ge;
    }

    /**
     * @param g Game
     * adds ball to game
     */
    public void addToGame(GameLevel g) {
        g.addSprite((Sprite) this);
    }
    /**
     * @param game Game
     * removes the ball from the game
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
    }
    /**
     * @param hl HitListener
     * adds a HitListener
     */
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }
    /**
     * @param hl HitListener
     * removes a HitListener
     */
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
}