// 318522018 Amitai Bloch
package game_system;
import objects.Collidable;
import shapes.Line;
import shapes.Point;
import shapes.Rectangle;

import java.util.ArrayList;

/**
 * class GameEnvironment.
 * creates a game environment for an object.
 */
public class GameEnvironment {

    private ArrayList<Collidable> col;

    /**
     * constructor for a gamenvironment.
     */
    public GameEnvironment() {
        this.col = new ArrayList<Collidable>();
    }
    /**
     * @param c (Collidable)
     * add the given collidable to the environment.
     */
    public void addCollidable(Collidable c) {
        this.col.add(c);
    }

    /**
     * @return col
     * returns cellection
     */
    public ArrayList<Collidable> getCol() {
        return col;
    }

    /**
     * @return CollisionInfo
     * @param trajectory (Line)
     * Assume an object moving from line.start() to line.end().
     * If this object will not collide with any of the collidables
     * in this collection, return null. Else, return the information
     * about the closest collision that is going to occur.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        Collidable collidable = null;
        Point point = null, repoint = null;
        double size, dis = 1000;
        size = this.col.size();
        if (size < 1) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            Rectangle rect = new Rectangle(this.col.get(i).getCollisionRectangle());
            if (trajectory.isIntersecting(rect.getUpLine())) {
                point = trajectory.intersectionWith(rect.getUpLine());
                if (point != null) {
                    if (trajectory.start().distance(point) < dis) {
                        dis = trajectory.start().distance(point);
                        collidable = this.col.get(i);
                        repoint = point;
                    }
                }
            }
            if (trajectory.isIntersecting(rect.getRightLine())) {
                point = trajectory.intersectionWith(rect.getRightLine());
                if (point != null) {
                    if (trajectory.start().distance(point) < dis) {
                        dis = trajectory.start().distance(point);
                        collidable = this.col.get(i);
                        repoint = point;
                    }
                }
            }
            if (trajectory.isIntersecting(rect.getLeftLine())) {
                point = trajectory.intersectionWith(rect.getLeftLine());
                if (point != null) {
                    if (trajectory.start().distance(point) < dis) {
                        dis = trajectory.start().distance(point);
                        collidable = this.col.get(i);
                        repoint = point;
                    }
                }
            }
            if (trajectory.isIntersecting(rect.getDownLine())) {
                point = trajectory.intersectionWith(rect.getDownLine());
                if (point != null) {
                    if (trajectory.start().distance(point) < dis) {
                        dis = trajectory.start().distance(point);
                        collidable = this.col.get(i);
                        repoint = point;
                    }
                }
            }
            }
        if (repoint == null) {
            return null;
        }
        CollisionInfo c = new CollisionInfo(repoint, collidable);
        return c;
    }

}
