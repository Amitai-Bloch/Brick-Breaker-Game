// 318522018 Amitai Bloch
package objects;
import shapes.Ball;
/**
 * interface HitListener.
 * a listener.
 */
public interface HitListener {
    /**.
     * @param beingHit Block
     * @param hitter Ball
     * This method is called whenever the beingHit object is hit.
     * The hitter parameter is the Ball that's doing the hitting.
     */
    void hitEvent(Block beingHit, Ball hitter);
}