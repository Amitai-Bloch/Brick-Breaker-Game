// 318522018 Amitai Bloch
package game_system;

import objects.Collidable;
import shapes.Point;

/**
 * class CollisionInfo.
 * stores info about a collision
 */
public class CollisionInfo {
    private Point collision;
    private Collidable collide;

    /**
     * @param collision (Point)
     * @param collide (Collidable)
     * constructor for a CollisionInfo instance
     */
    public CollisionInfo(Point collision, Collidable collide) {
        this.collision = collision;
        this.collide = collide;
    }

    /**
     * @param info (CollisionInfo)
     * constructor for a CollisionInfo instance
     */
    public CollisionInfo(CollisionInfo info) {
        this.collision = info.collision;
        this.collide = info.collide;
    }

    /**
     * @return Point
     * return the point at which the collision occurs.
     */
    public Point collisionPoint() {
        return this.collision;
    }

    /**
     * @return Collidable
     * return the collidable object involved in the collision.
     */
    public Collidable collisionObject() {
        return this.collide;
    }
}
