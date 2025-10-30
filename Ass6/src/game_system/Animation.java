// 318522018 Amitai Bloch
package game_system;
import biuoop.DrawSurface;
/**
 * interface Animation.
 * Creates an animation.
 */
public interface Animation {
    /**.
     * @param d DrawSurface
     * does one frame of animation on a given surface
     */
    void doOneFrame(DrawSurface d);
    /**.
     * @return boolean
     checks if running the animation should stop
     */
    boolean shouldStop();
}
