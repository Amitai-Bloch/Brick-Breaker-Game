// 318522018 Amitai Bloch
package objects;

import shapes.Ball;
import shapes.Point;
import shapes.Rectangle;

/**
 * interface Collidable.
 * Collidable is an object that you can collide with.
 */
public interface Collidable {

    /**.
     *  @return the "collision shape" of the object.
     */
    Rectangle getCollisionRectangle();

    /**.
     * @return Velocity
     * @param collisionPoint Point
     * @param currentVelocity Velocity
     * @param hitter Ball
     *  Notify the object that we collided with it at collisionPoint with
     *  a given velocity.
     *  The return is the new velocity expected after the hit (based on
     *  the force the object inflicted on us).
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}
